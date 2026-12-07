-- Wards / communes, school records and managed reference lists (roadmap R-09; schema §4.2, §4.3, §7.4, §9.2).
-- The foreign keys of school.nearest_station_id (R-10) and of later tables are added with them (C-13).

CREATE TABLE ward_commune (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  name text COLLATE "vi-x-icu" NOT NULL UNIQUE CHECK (char_length(name) <= 100),
  name_search text NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);

-- The 126 commune-level units of Hà Nội in force since 2025-07-01 (FR-SCH-004, P-11): Resolution
-- 1656/NQ-UBTVQH15 of the National Assembly Standing Committee, 16 June 2025, Article 1 — 51 phường
-- (clauses 1 to 51) and 75 xã (clauses 52 to 126), in the order of the clauses. Clauses 1 to 115 were
-- checked against the text of the resolution on 2026-12-07; the names of clauses 116 to 126 are checked
-- by the product owner against the official text before this migration is merged.
-- name_search: lower case, without diacritics, đ → d (C-11), as SearchText.normalize computes it.
INSERT INTO ward_commune (name, name_search) VALUES
  ('Phường Hoàn Kiếm', 'phuong hoan kiem'),
  ('Phường Cửa Nam', 'phuong cua nam'),
  ('Phường Ba Đình', 'phuong ba dinh'),
  ('Phường Ngọc Hà', 'phuong ngoc ha'),
  ('Phường Giảng Võ', 'phuong giang vo'),
  ('Phường Hai Bà Trưng', 'phuong hai ba trung'),
  ('Phường Vĩnh Tuy', 'phuong vinh tuy'),
  ('Phường Bạch Mai', 'phuong bach mai'),
  ('Phường Đống Đa', 'phuong dong da'),
  ('Phường Kim Liên', 'phuong kim lien'),
  ('Phường Văn Miếu - Quốc Tử Giám', 'phuong van mieu - quoc tu giam'),
  ('Phường Láng', 'phuong lang'),
  ('Phường Ô Chợ Dừa', 'phuong o cho dua'),
  ('Phường Hồng Hà', 'phuong hong ha'),
  ('Phường Lĩnh Nam', 'phuong linh nam'),
  ('Phường Hoàng Mai', 'phuong hoang mai'),
  ('Phường Vĩnh Hưng', 'phuong vinh hung'),
  ('Phường Tương Mai', 'phuong tuong mai'),
  ('Phường Định Công', 'phuong dinh cong'),
  ('Phường Hoàng Liệt', 'phuong hoang liet'),
  ('Phường Yên Sở', 'phuong yen so'),
  ('Phường Thanh Xuân', 'phuong thanh xuan'),
  ('Phường Khương Đình', 'phuong khuong dinh'),
  ('Phường Phương Liệt', 'phuong phuong liet'),
  ('Phường Cầu Giấy', 'phuong cau giay'),
  ('Phường Nghĩa Đô', 'phuong nghia do'),
  ('Phường Yên Hòa', 'phuong yen hoa'),
  ('Phường Tây Hồ', 'phuong tay ho'),
  ('Phường Phú Thượng', 'phuong phu thuong'),
  ('Phường Tây Tựu', 'phuong tay tuu'),
  ('Phường Phú Diễn', 'phuong phu dien'),
  ('Phường Xuân Đỉnh', 'phuong xuan dinh'),
  ('Phường Đông Ngạc', 'phuong dong ngac'),
  ('Phường Thượng Cát', 'phuong thuong cat'),
  ('Phường Từ Liêm', 'phuong tu liem'),
  ('Phường Xuân Phương', 'phuong xuan phuong'),
  ('Phường Tây Mỗ', 'phuong tay mo'),
  ('Phường Đại Mỗ', 'phuong dai mo'),
  ('Phường Long Biên', 'phuong long bien'),
  ('Phường Bồ Đề', 'phuong bo de'),
  ('Phường Việt Hưng', 'phuong viet hung'),
  ('Phường Phúc Lợi', 'phuong phuc loi'),
  ('Phường Hà Đông', 'phuong ha dong'),
  ('Phường Dương Nội', 'phuong duong noi'),
  ('Phường Yên Nghĩa', 'phuong yen nghia'),
  ('Phường Phú Lương', 'phuong phu luong'),
  ('Phường Kiến Hưng', 'phuong kien hung'),
  ('Phường Thanh Liệt', 'phuong thanh liet'),
  ('Phường Chương Mỹ', 'phuong chuong my'),
  ('Phường Sơn Tây', 'phuong son tay'),
  ('Phường Tùng Thiện', 'phuong tung thien'),
  ('Xã Thanh Trì', 'xa thanh tri'),
  ('Xã Đại Thanh', 'xa dai thanh'),
  ('Xã Nam Phù', 'xa nam phu'),
  ('Xã Ngọc Hồi', 'xa ngoc hoi'),
  ('Xã Thượng Phúc', 'xa thuong phuc'),
  ('Xã Thường Tín', 'xa thuong tin'),
  ('Xã Chương Dương', 'xa chuong duong'),
  ('Xã Hồng Vân', 'xa hong van'),
  ('Xã Phú Xuyên', 'xa phu xuyen'),
  ('Xã Phượng Dực', 'xa phuong duc'),
  ('Xã Chuyên Mỹ', 'xa chuyen my'),
  ('Xã Đại Xuyên', 'xa dai xuyen'),
  ('Xã Thanh Oai', 'xa thanh oai'),
  ('Xã Bình Minh', 'xa binh minh'),
  ('Xã Tam Hưng', 'xa tam hung'),
  ('Xã Dân Hòa', 'xa dan hoa'),
  ('Xã Vân Đình', 'xa van dinh'),
  ('Xã Ứng Thiên', 'xa ung thien'),
  ('Xã Hòa Xá', 'xa hoa xa'),
  ('Xã Ứng Hòa', 'xa ung hoa'),
  ('Xã Mỹ Đức', 'xa my duc'),
  ('Xã Hồng Sơn', 'xa hong son'),
  ('Xã Phúc Sơn', 'xa phuc son'),
  ('Xã Hương Sơn', 'xa huong son'),
  ('Xã Phú Nghĩa', 'xa phu nghia'),
  ('Xã Xuân Mai', 'xa xuan mai'),
  ('Xã Trần Phú', 'xa tran phu'),
  ('Xã Hòa Phú', 'xa hoa phu'),
  ('Xã Quảng Bị', 'xa quang bi'),
  ('Xã Minh Châu', 'xa minh chau'),
  ('Xã Quảng Oai', 'xa quang oai'),
  ('Xã Vật Lại', 'xa vat lai'),
  ('Xã Cổ Đô', 'xa co do'),
  ('Xã Bất Bạt', 'xa bat bat'),
  ('Xã Suối Hai', 'xa suoi hai'),
  ('Xã Ba Vì', 'xa ba vi'),
  ('Xã Yên Bài', 'xa yen bai'),
  ('Xã Đoài Phương', 'xa doai phuong'),
  ('Xã Phúc Thọ', 'xa phuc tho'),
  ('Xã Phúc Lộc', 'xa phuc loc'),
  ('Xã Hát Môn', 'xa hat mon'),
  ('Xã Thạch Thất', 'xa thach that'),
  ('Xã Hạ Bằng', 'xa ha bang'),
  ('Xã Tây Phương', 'xa tay phuong'),
  ('Xã Hòa Lạc', 'xa hoa lac'),
  ('Xã Yên Xuân', 'xa yen xuan'),
  ('Xã Quốc Oai', 'xa quoc oai'),
  ('Xã Hưng Đạo', 'xa hung dao'),
  ('Xã Kiều Phú', 'xa kieu phu'),
  ('Xã Phú Cát', 'xa phu cat'),
  ('Xã Hoài Đức', 'xa hoai duc'),
  ('Xã Dương Hòa', 'xa duong hoa'),
  ('Xã Sơn Đồng', 'xa son dong'),
  ('Xã An Khánh', 'xa an khanh'),
  ('Xã Đan Phượng', 'xa dan phuong'),
  ('Xã Ô Diên', 'xa o dien'),
  ('Xã Liên Minh', 'xa lien minh'),
  ('Xã Gia Lâm', 'xa gia lam'),
  ('Xã Thuận An', 'xa thuan an'),
  ('Xã Bát Tràng', 'xa bat trang'),
  ('Xã Phù Đổng', 'xa phu dong'),
  ('Xã Thư Lâm', 'xa thu lam'),
  ('Xã Đông Anh', 'xa dong anh'),
  ('Xã Phúc Thịnh', 'xa phuc thinh'),
  ('Xã Thiên Lộc', 'xa thien loc'),
  ('Xã Vĩnh Thanh', 'xa vinh thanh'),
  ('Xã Mê Linh', 'xa me linh'),
  ('Xã Yên Lãng', 'xa yen lang'),
  ('Xã Tiến Thắng', 'xa tien thang'),
  ('Xã Quang Minh', 'xa quang minh'),
  ('Xã Sóc Sơn', 'xa soc son'),
  ('Xã Đa Phúc', 'xa da phuc'),
  ('Xã Nội Bài', 'xa noi bai'),
  ('Xã Trung Giã', 'xa trung gia'),
  ('Xã Kim Anh', 'xa kim anh');

CREATE TABLE school (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  official_name text COLLATE "vi-x-icu" NOT NULL CHECK (char_length(official_name) BETWEEN 1 AND 200),
  official_name_search text NOT NULL,
  full_address text NOT NULL CHECK (char_length(full_address) BETWEEN 1 AND 300),
  full_address_search text NOT NULL,
  ward_commune_id uuid NOT NULL REFERENCES ward_commune (id),
  level text NOT NULL CHECK (level IN ('primary', 'lower_secondary', 'upper_secondary')),
  ownership text NOT NULL CHECK (ownership IN ('public', 'private', 'international')),
  latitude numeric(9,6),
  longitude numeric(9,6),
  general_email text CHECK (char_length(general_email) <= 254),
  phone text CHECK (char_length(phone) <= 30),
  school_code text CHECK (char_length(school_code) <= 20),
  source_note text NOT NULL CHECK (char_length(source_note) BETWEEN 1 AND 500),
  is_active boolean NOT NULL DEFAULT true,
  participating_since timestamptz,
  nearest_station_id uuid,
  nearest_station_km numeric(6,2),
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now(),
  CHECK ((latitude IS NULL) = (longitude IS NULL)),
  CHECK (latitude IS NULL OR (latitude BETWEEN 20.50 AND 21.40 AND longitude BETWEEN 105.25 AND 106.05)),
  CHECK ((nearest_station_id IS NULL) = (nearest_station_km IS NULL))
);
CREATE UNIQUE INDEX school_code_key ON school (school_code) WHERE school_code IS NOT NULL;
CREATE UNIQUE INDEX school_name_ward_level_key ON school (lower(official_name), ward_commune_id, level) WHERE school_code IS NULL;
CREATE INDEX school_ward_idx ON school (ward_commune_id);
CREATE INDEX school_name_search_idx ON school (official_name_search);
CREATE INDEX school_map_idx ON school (is_active, participating_since);
ALTER TABLE account ADD FOREIGN KEY (linked_school_id) REFERENCES school (id) ON DELETE SET NULL;

-- Managed reference lists (FR-ADM-031): add, rename, retire, reinstate; never delete.
CREATE TABLE difficulty_category (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  name text NOT NULL UNIQUE CHECK (char_length(name) BETWEEN 1 AND 100),
  is_retired boolean NOT NULL DEFAULT false,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);
INSERT INTO difficulty_category (name) VALUES ('Finance'), ('Staffing'), ('Information'), ('Time'), ('Facilities'), ('Permits');

CREATE TABLE pollution_cause_type (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  name text NOT NULL UNIQUE CHECK (char_length(name) BETWEEN 1 AND 100),
  is_retired boolean NOT NULL DEFAULT false,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);
INSERT INTO pollution_cause_type (name) VALUES ('Construction site'), ('Traffic'), ('Waste burning'), ('Industry'), ('Other');

CREATE TABLE forwarded_to_unit (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  name text NOT NULL UNIQUE CHECK (char_length(name) BETWEEN 1 AND 100),
  is_retired boolean NOT NULL DEFAULT false,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);
