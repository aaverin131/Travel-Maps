-- Initial Travel Maps schema. Coordinates are stored as plain doubles;
-- the PostGIS extension is enabled in advance so that spatial column types
-- can be introduced in later migrations without an extension change.

CREATE EXTENSION IF NOT EXISTS postgis;

CREATE TABLE trips (
    id          UUID PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    origin_lat  DOUBLE PRECISION NOT NULL,
    origin_lng  DOUBLE PRECISION NOT NULL,
    dest_lat    DOUBLE PRECISION NOT NULL,
    dest_lng    DOUBLE PRECISION NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL,
    updated_at  TIMESTAMPTZ NOT NULL
);

CREATE TABLE segments (
    id            UUID PRIMARY KEY,
    trip_id       UUID NOT NULL REFERENCES trips(id) ON DELETE CASCADE,
    order_index   INTEGER NOT NULL,
    mode          VARCHAR(16) NOT NULL,
    origin_lat    DOUBLE PRECISION NOT NULL,
    origin_lng    DOUBLE PRECISION NOT NULL,
    dest_lat      DOUBLE PRECISION NOT NULL,
    dest_lng      DOUBLE PRECISION NOT NULL,
    depart_time   TIMESTAMPTZ,
    arrive_time   TIMESTAMPTZ,
    cost_cents    INTEGER,
    description   VARCHAR(512),
    external_url  VARCHAR(1024),
    CONSTRAINT segments_trip_order_unique UNIQUE (trip_id, order_index)
);

CREATE INDEX idx_segments_trip_id ON segments(trip_id);
