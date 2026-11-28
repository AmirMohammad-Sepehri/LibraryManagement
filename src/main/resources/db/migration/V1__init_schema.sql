CREATE TABLE users
(
    id         BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    username   VARCHAR(255) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    role       VARCHAR(255) NOT NULL
);

CREATE TABLE books
(
    id           BIGSERIAL PRIMARY KEY,
    created_at   TIMESTAMP,
    updated_at   TIMESTAMP,
    title        VARCHAR(255) NOT NULL,
    author       VARCHAR(255) NOT NULL,
    isbn         BIGINT       NOT NULL UNIQUE,
    publish_year DATE         NOT NULL,
    is_available BOOLEAN      NOT NULL,
    is_deleted   BOOLEAN      NOT NULL
);

CREATE TABLE borrow_records
(
    id          BIGSERIAL PRIMARY KEY,
    created_at  TIMESTAMP,
    updated_at  TIMESTAMP,
    book_id     BIGINT,
    user_id     BIGINT    NOT NULL,
    borrow_date TIMESTAMP NOT NULL,
    return_date TIMESTAMP,
    is_returned BOOLEAN   NOT NULL,
    CONSTRAINT fk_borrow_book FOREIGN KEY (book_id) REFERENCES books (id),
    CONSTRAINT fk_borrow_user FOREIGN KEY (user_id) REFERENCES users (id)
);