INSERT INTO USERS (username, password, enabled, role) VALUES ('Jon',    '$2a$10$Kx92V4tTbZZ7gr5bDGt4EeO.luoQTAXCeyDQLBuhDgYJ.150HILHC', true, 'ROLE_VENDOR');
INSERT INTO USERS (username, password, enabled, role) VALUES ('mosi', '$2a$10$Kx92V4tTbZZ7gr5bDGt4EeO.luoQTAXCeyDQLBuhDgYJ.150HILHC', true, 'ROLE_GUEST');
INSERT INTO USERS (username, password, enabled, role) VALUES ('guest2', '{bcrypt}$2a$10$Dow1knr/12.uYz7kUjeIi.h7OBnFZq9/DQk5BZv3BxZQj8N0TOOPi', true, 'ROLE_GUEST');
INSERT INTO USERS (username, password, enabled, role) VALUES ('guest3', '{bcrypt}$2a$10$Dow1knr/12.uYz7kUjeIi.h7OBnFZq9/DQk5BZv3BxZQj8N0TOOPi', true, 'ROLE_GUEST');
INSERT INTO USERS (username, password, enabled, role) VALUES ('guest4', '{bcrypt}$2a$10$Dow1knr/12.uYz7kUjeIi.h7OBnFZq9/DQk5BZv3BxZQj8N0TOOPi', true, 'ROLE_GUEST');
INSERT INTO USERS (username, password, enabled, role) VALUES ('guest5', '{bcrypt}$2a$10$Dow1knr/12.uYz7kUjeIi.h7OBnFZq9/DQk5BZv3BxZQj8N0TOOPi', true, 'ROLE_GUEST');

INSERT INTO TICKET (name, price, eventDate, eventTime, venue, seatNumber, userId) VALUES ('Concert Yaani Acropolis', 50.00, '2024-07-20', '19:00', 'Venue A', 'A1', 2);
INSERT INTO TICKET (name, price, eventDate, eventTime, venue, seatNumber, userId) VALUES ('Concert Yaani Memphis', 75.00, '2024-07-21', '21:00', 'Venue B', 'B1', 4);
INSERT INTO TICKET (name, price, eventDate, eventTime, venue, seatNumber, userId) VALUES ('Concert Yaani Tehran', 15.00, '2024-07-22', '22:00', 'Venue A', 'C1', 3);
INSERT INTO TICKET (name, price, eventDate, eventTime, venue, seatNumber, userId) VALUES ('Concert Yaani Toronto', 45.00, '2024-07-23', '23:00', 'Venue C', 'D1', 2);
INSERT INTO TICKET (name, price, eventDate, eventTime, venue, seatNumber, userId) VALUES ('Concert Yaani Karaj', 35.00, '2024-07-25', '10:00', 'Venue A', 'A1', 4);
