-- PostgreSQL 16+
CREATE TABLE categories (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500) NOT NULL
);

CREATE TABLE books (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    title          VARCHAR(200) NOT NULL,
    author_name    VARCHAR(150) NOT NULL,
    isbn           VARCHAR(17)  NOT NULL UNIQUE,
    published_year INTEGER      NOT NULL CHECK (published_year BETWEEN 1450 AND 2100),
    category_id    BIGINT       NOT NULL REFERENCES categories(id) ON DELETE RESTRICT
);

CREATE INDEX idx_books_category_id ON books(category_id);
