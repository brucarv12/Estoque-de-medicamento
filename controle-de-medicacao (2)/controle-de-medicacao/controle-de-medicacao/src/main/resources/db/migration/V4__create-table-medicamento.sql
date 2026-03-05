CREATE TABLE medicamento (
    id_medicamento SERIAL PRIMARY KEY,
    id_categoria INT,
    nome VARCHAR(255) NOT NULL,
    quantidade INTEGER NOT NULL DEFAULT 0,
    preco_unitario NUMERIC(10,2) NOT NULL DEFAULT 0,
    FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria) ON DELETE SET NULL
);