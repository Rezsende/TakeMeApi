ALTER TABLE venda
    ALTER COLUMN valor TYPE BIGINT
        USING valor::bigint;

ALTER TABLE venda
    ALTER COLUMN total TYPE BIGINT
        USING total::bigint;
