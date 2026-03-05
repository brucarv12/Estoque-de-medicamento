CREATE TABLE medicamento_fornecedor (
    id_medicamento INT,
    id_fornecedor INT,
    PRIMARY KEY (id_medicamento, id_fornecedor),
    FOREIGN KEY (id_medicamento) REFERENCES medicamento(id_medicamento) ON DELETE CASCADE,
    FOREIGN KEY (id_fornecedor) REFERENCES fornecedor(id_fornecedor) ON DELETE CASCADE
);