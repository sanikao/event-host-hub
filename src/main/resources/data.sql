INSERT INTO hosts (full_name, city, languages, specialization, price_per_event, experience_years, available, average_rating)
VALUES ('Aibek Toktomushev', 'Bishkek', 'Kyrgyz, Russian', 'Weddings & Toy', 650.0, 8, 1, 5.0);

INSERT INTO hosts (full_name, city, languages, specialization, price_per_event, experience_years, available, average_rating)
VALUES ('Elena Morozova', 'Bishkek', 'Russian, English', 'Corporate & Gala', 800.0, 6, 1, 4.7);

INSERT INTO hosts (full_name, city, languages, specialization, price_per_event, experience_years, available, average_rating)
VALUES ('Nurlan Osmonov', 'Osh', 'Kyrgyz, Russian', 'Birthdays & Banquets', 450.0, 4, 1, 4.5);

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (1, 'Meerim', 'Wedding', 5, 'Amazing energy, kept all 200 guests engaged without awkward moments.');

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (1, 'Daniyar', 'Toy', 5, 'Great balance of tradition and modern humor.');

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (2, 'Alina', 'Corporate', 5, 'Very professional hosting for an international team event.');

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (2, 'Timur', 'Gala Dinner', 5, 'Elegant style and perfect timing for every part of the program.');

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (2, 'Aizada', 'Corporate', 4, 'Good host, but the program was a bit long.');

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (3, 'Bakyt', 'Birthday', 5, 'Fun games for both kids and adults.');

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (3, 'Asel', 'Banquet', 4, 'Nice host, music could be better.');

INSERT INTO bookings (host_id, client_name, client_phone, event_date, event_type, status)
VALUES (1, 'Cholpon', '+996 555 123 456', '2026-12-26', 'Wedding', 'PENDING');

INSERT INTO categories (name) VALUES ('Wedding');
INSERT INTO categories (name) VALUES ('Toy');
INSERT INTO categories (name) VALUES ('Corporate');
INSERT INTO categories (name) VALUES ('Gala');
INSERT INTO categories (name) VALUES ('Birthday');
INSERT INTO categories (name) VALUES ('Banquet');

-- Aibek: Wedding, Toy, Banquet
INSERT INTO host_categories (host_id, category_id) VALUES (1, 1);
INSERT INTO host_categories (host_id, category_id) VALUES (1, 2);
INSERT INTO host_categories (host_id, category_id) VALUES (1, 6);
-- Elena: Wedding, Corporate, Gala
INSERT INTO host_categories (host_id, category_id) VALUES (2, 1);
INSERT INTO host_categories (host_id, category_id) VALUES (2, 3);
INSERT INTO host_categories (host_id, category_id) VALUES (2, 4);
-- Nurlan: Birthday, Banquet
INSERT INTO host_categories (host_id, category_id) VALUES (3, 5);
INSERT INTO host_categories (host_id, category_id) VALUES (3, 6);
