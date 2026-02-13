-- ========================================
-- CRIAÇÃO DAS TABELAS
-- ========================================

CREATE TABLE cargo (
    id_cargo SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL
);

CREATE TABLE departamento (
    id_departamento SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    localizacao VARCHAR(100)
);

CREATE TABLE funcionario (
    id_funcionario SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    email VARCHAR(100),
    id_cargo INT REFERENCES cargo(id_cargo),
    id_departamento INT REFERENCES departamento(id_departamento),
    idade INT,
    telefone VARCHAR(20)
);

CREATE TABLE folha_pagamento (
    id_folha SERIAL PRIMARY KEY,
    id_funcionario INT REFERENCES funcionario(id_funcionario),
    salario_bruto NUMERIC(10,2),
    descontos NUMERIC(10,2),
    salario_liquido NUMERIC(10,2),
    data_pagamento DATE DEFAULT CURRENT_DATE
);

-- ========================================
-- DADOS INICIAIS
-- ========================================

INSERT INTO cargo (nome) VALUES
('Analista RH'),
('Desenvolvedor'),
('Gerente'),
('Suporte Técnico');

INSERT INTO departamento (nome, localizacao) VALUES
('Recursos Humanos', 'Sede Administrativa'),
('Tecnologia da Informação', 'Sede Administrativa');