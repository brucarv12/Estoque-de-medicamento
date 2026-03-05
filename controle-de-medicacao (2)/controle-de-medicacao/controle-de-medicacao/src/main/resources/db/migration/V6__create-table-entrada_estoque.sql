CREATE TABLE entrada_estoque (
    id_entrada SERIAL PRIMARY KEY,
    data_entrada DATE NOT NULL DEFAULT CURRENT_DATE,
    quantidade INT NOT NULL,
    id_medicamento INT,
    id_fornecedor INT,
    FOREIGN KEY (id_medicamento) REFERENCES medicamento(id_medicamento) ON DELETE CASCADE,
    FOREIGN KEY (id_fornecedor) REFERENCES fornecedor(id_fornecedor) ON DELETE SET NULL
);