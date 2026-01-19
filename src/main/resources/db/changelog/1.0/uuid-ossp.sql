--liquibase formatted sql
--changeset Andr33w:itk-project-001
--logicalFilePath:1.0/authors.sql

CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

--rollback drop extension uuid-ossp;