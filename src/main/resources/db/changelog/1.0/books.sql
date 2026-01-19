--liquibase formatted sql
--changeset Andr33w:itk-project-003
--logicalFilePath:1.0/books.sql

CREATE TABLE IF NOT EXISTS books (
    id          UUID            PRIMARY KEY DEFAULT uuid_generate_v4(),
    title       TEXT            NOT NULL,
    author_id   UUID            NOT NULL,
    CONSTRAINT fk_author        FOREIGN KEY (author_id) REFERENCES authors(id) ON DELETE CASCADE
);

--rollback DROP TABLE IF EXISTS books;