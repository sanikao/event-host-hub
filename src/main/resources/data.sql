INSERT INTO hosts (full_name, city, languages, specialization, price_per_event, experience_years, available, average_rating)
VALUES ('Aibek Toktomushev', 'Bishkek', 'Kyrgyz, Russian', 'Weddings & Toy', 650.0, 8, 1, 4.9);

INSERT INTO hosts (full_name, city, languages, specialization, price_per_event, experience_years, available, average_rating)
VALUES ('Elena Morozova', 'Bishkek', 'Russian, English', 'Corporate & Gala', 800.0, 6, 1, 4.8);

INSERT INTO hosts (full_name, city, languages, specialization, price_per_event, experience_years, available, average_rating)
VALUES ('Nurlan Osmonov', 'Osh', 'Kyrgyz, Russian', 'Birthdays & Banquets', 450.0, 4, 1, 4.5);

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (1, 'Meerim', 'Wedding', 5, 'Amazing energy, kept all 200 guests engaged without awkward moments.');

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (1, 'Daniyar', 'Toy', 5, 'Great balance of tradition and modern humor.');

INSERT INTO reviews (host_id, author_name, event_type, rating, comment)
VALUES (2, 'Alina', 'Corporate', 5, 'Very professional hosting for an international team event.');

INSERT INTO bookings (host_id, client_name, client_phone, event_date, event_type, status)
VALUES (1, 'Cholpon', '+996 555 123 456', '2026-12-26', 'Wedding', 'PENDING');