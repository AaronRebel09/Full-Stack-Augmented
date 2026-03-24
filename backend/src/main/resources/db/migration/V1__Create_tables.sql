-- V1__Create_tables.sql

CREATE TABLE artist (
    id BIGINT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    picture VARCHAR(500),
    picture_small VARCHAR(500),
    picture_medium VARCHAR(500),
    picture_big VARCHAR(500),
    picture_xl VARCHAR(500)
);

CREATE TABLE album (
    id BIGINT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    cover VARCHAR(500),
    cover_small VARCHAR(500),
    cover_medium VARCHAR(500),
    cover_big VARCHAR(500),
    cover_xl VARCHAR(500),
    artist_id BIGINT REFERENCES artist(id)
);

CREATE TABLE track (
    id BIGINT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    duration INTEGER,
    preview VARCHAR(500),
    album_id BIGINT REFERENCES album(id)
);

CREATE TABLE trending_chart (
    id SERIAL PRIMARY KEY,
    track_id BIGINT REFERENCES track(id),
    position INTEGER NOT NULL,
    fetched_at TIMESTAMP NOT NULL
);