package org.airconnecthanoi.schools;

/** CI probe: the schools module reaches into accounts.internal (must fail). */
public class SchoolProbe {

	org.airconnecthanoi.accounts.internal.AccountRepositoryProbe leak;
}
