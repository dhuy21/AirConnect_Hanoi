package org.airconnecthanoi.shared.web;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.airconnecthanoi.shared.web.problem.ApiException;
import org.springframework.stereotype.Component;

/**
 * Limits per network address, counted in memory by each instance (product owner,
 * 2026-12-06): with at most two instances a limit is at most doubled. Limits per
 * account are counted in the database by the module concerned (NFR-021).
 */
@Component
public class RateLimiter {

	private static final int CLEAN_UP_EVERY = 1000;

	private final Clock clock;

	private final Map<String, Deque<Instant>> hits = new ConcurrentHashMap<>();

	private int calls;

	public RateLimiter(Clock clock) {
		this.clock = clock;
	}

	/**
	 * Counts one request of {@code action} from {@code address}; refuses it with
	 * {@code 429} and the time to wait when {@code limit} requests were already
	 * counted within {@code window}.
	 */
	public void check(String action, String address, int limit, Duration window) {
		Instant now = clock.instant();
		Deque<Instant> times = hits.computeIfAbsent(action + "|" + address, (key) -> new ArrayDeque<>());
		synchronized (times) {
			while (!times.isEmpty() && !times.peekFirst().isAfter(now.minus(window))) {
				times.pollFirst();
			}
			if (times.size() >= limit) {
				throw ApiException.tooManyRequests(Duration.between(now, times.peekFirst().plus(window)));
			}
			times.addLast(now);
		}
		cleanUp(now, window);
	}

	private synchronized void cleanUp(Instant now, Duration window) {
		if (++calls % CLEAN_UP_EVERY != 0) {
			return;
		}
		hits.values().removeIf((times) -> {
			synchronized (times) {
				return times.isEmpty() || !times.peekLast().isAfter(now.minus(window));
			}
		});
	}
}
