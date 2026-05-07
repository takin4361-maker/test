use bus_ticket_pro;
INSERT IGNORE INTO locations (id, name) VALUES (1, 'Hà Nội');
INSERT IGNORE INTO locations (id, name) VALUES (2, 'Hải Phòng');
INSERT IGNORE INTO locations (id, name) VALUES (3, 'Nam Định');
INSERT IGNORE INTO locations (id, name) VALUES (4, 'Ninh Bình');
INSERT IGNORE INTO locations (id, name) VALUES (5, 'Thanh Hóa');

INSERT IGNORE INTO routes (id, departure_id, arrival_id, distance) VALUES (1, 1, 2, 120.5); -- Hà Nội -> Hải Phòng
INSERT IGNORE INTO routes (id, departure_id, arrival_id, distance) VALUES (2, 1, 3, 90.0);  -- Hà Nội -> Nam Định
INSERT IGNORE INTO routes (id, departure_id, arrival_id, distance) VALUES (3, 1, 5, 150.0); -- Hà Nội -> Thanh Hóa