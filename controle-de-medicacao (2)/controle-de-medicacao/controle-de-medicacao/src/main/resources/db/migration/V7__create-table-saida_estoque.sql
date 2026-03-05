CREATE TABLE saida_estoque (
    id_saida SERIAL PRIMARY KEY,
    data_saida DATE NOT NULL DEFAULT CURRENT_DATE,
    quantidade INT NOT NULL,
    destino VARCHAR(255),
    id_medicamento INT,
    FOREIGN KEY (id_medicamento) REFERENCES medicamento(id_medicamento) ON DELETE CASCADE
);