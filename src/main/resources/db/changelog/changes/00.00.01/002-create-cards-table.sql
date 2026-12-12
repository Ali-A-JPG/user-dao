CREATE TABLE cards (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id BIGINT NOT NULL,
    card_number VARCHAR(19) NOT NULL UNIQUE,
    active BOOLEAN NOT NULL DEFAULT TRUE,

    CONSTRAINT fk_cards_user
                   FOREIGN KEY (user_id) REFERENCES users(id)

);

CREATE INDEX idx_cards_user_id ON cards(user_id);