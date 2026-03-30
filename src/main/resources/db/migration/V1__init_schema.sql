CREATE TABLE user_status (
     id INT IDENTITY(1,1) PRIMARY KEY,
     name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE roles (
       id INT IDENTITY(1,1) PRIMARY KEY,
       name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE users (
       id UNIQUEIDENTIFIER PRIMARY KEY,
       name VARCHAR(100) NOT NULL,
       surname VARCHAR(100),
       email VARCHAR(150) UNIQUE NOT NULL,
       password VARCHAR(255) NOT NULL,
       phone VARCHAR(20) UNIQUE NOT NULL,
       status_id INT NOT NULL,
       email_verification_token VARCHAR(255),
       email_verified_at DATETIME2,
       created_at DATETIME2 NOT NULL,
       updated_at DATETIME2,
       CONSTRAINT fk_user_status FOREIGN KEY (status_id) REFERENCES user_status(id)
);

CREATE TABLE user_roles (
        user_id UNIQUEIDENTIFIER,
        role_id INT,
        PRIMARY KEY (user_id, role_id),
        CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id),
        CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES roles(id)
);