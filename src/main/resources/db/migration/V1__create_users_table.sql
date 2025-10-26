 CREATE TABLE users(

    id BIGINT AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(10) NOT NULL,
    address VARCHAR(255) NOT NULL,
    profile_headline VARCHAR(255) NOT NULL,
    PRIMARY KEY(id),
    CONSTRAINT uc_email UNIQUE(email)

 );