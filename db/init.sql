-- Run as a PostgreSQL superuser (e.g. `postgres`)
CREATE USER oop_app_user WITH PASSWORD 'SecurePass123!';
CREATE DATABASE oop_spring_db OWNER oop_app_user;
GRANT ALL PRIVILEGES ON DATABASE oop_spring_db TO oop_app_user;
\c oop_spring_db
GRANT USAGE, CREATE ON SCHEMA public TO oop_app_user;

