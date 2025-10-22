CREATE TABLE IF NOT EXISTS TICKET (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50),
    price DOUBLE,
    eventDate DATE,
    eventTime TIME,
    venue VARCHAR(100),
    seatNumber VARCHAR(20),
    userId BIGINT
);

CREATE TABLE IF NOT EXISTS USERS (
    userId BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(100),
    enabled BOOLEAN,
    role VARCHAR(50)
);




