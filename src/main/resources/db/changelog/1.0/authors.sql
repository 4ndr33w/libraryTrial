--liquibase formatted sql
--changeset Andr33w:itk-project-002
--logicalFilePath:1.0/authors.sql

CREATE TABLE IF NOT EXISTS authors (

    id          UUID            PRIMARY KEY DEFAULT uuid_generate_v4(),
    name        TEXT            NOT NULL
);

--rollback DROP TABLE IF EXISTS authors;