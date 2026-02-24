INSERT INTO usuarios (nome, cpf, email, telefone, ativo)
VALUES
    ('Victor Silva', '11111111111', 'victor@email.com', '11999999999', TRUE),
    ('Maria Souza', '22222222222', 'maria@email.com', '11988888888', TRUE),
    ('Carlos Inativo', '33333333333', 'carlos@email.com', '11977777777', FALSE);


INSERT INTO livros (isbn, titulo, autor, categoria, ano_publicacao, quantidade_disponivel, quantidade_total)
VALUES
    ('978000000001', 'Clean Code', 'Robert Martin', 'TECNICO', 2008, 3, 3),
    ('978000000002', 'O Pequeno Príncipe', 'Antoine de Saint-Exupéry', 'INFANTIL', 1943, 5, 5),
    ('978000000003', 'Livro Esgotado', 'Autor Teste', 'FICCAO', 2020, 0, 2);


-- Empréstimo ATIVO
INSERT INTO emprestimos
(usuario_id, livro_id, data_prevista_devolucao, status, valor_multa)
VALUES
    (1, 1, DATEADD('DAY', 7, CURRENT_TIMESTAMP), 'ATIVO', NULL);

-- Empréstimo DEVOLVIDO
INSERT INTO emprestimos
(usuario_id, livro_id, data_prevista_devolucao, data_devolucao, status, valor_multa)
VALUES
    (2, 2, DATEADD('DAY', -10, CURRENT_TIMESTAMP), CURRENT_TIMESTAMP, 'DEVOLVIDO', 0.00);

-- Empréstimo ATRASADO
INSERT INTO emprestimos
(usuario_id, livro_id, data_prevista_devolucao, status, valor_multa)
VALUES
    (1, 2, DATEADD('DAY', -5, CURRENT_TIMESTAMP), 'ATRASADO', 15.50);