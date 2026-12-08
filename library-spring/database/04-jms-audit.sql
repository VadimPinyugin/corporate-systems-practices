-- Миграция для практической работы №4. Выполняется один раз в library_db.
CREATE TABLE change_log (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    occurred_at TIMESTAMP WITH TIME ZONE NOT NULL,
    operation   VARCHAR(10) NOT NULL CHECK (operation IN ('CREATE', 'UPDATE', 'DELETE')),
    entity_type VARCHAR(50) NOT NULL,
    entity_id   BIGINT NOT NULL,
    details     TEXT NOT NULL
);

CREATE INDEX idx_change_log_occurred_at ON change_log (occurred_at DESC);
CREATE INDEX idx_change_log_entity ON change_log (entity_type, entity_id);
