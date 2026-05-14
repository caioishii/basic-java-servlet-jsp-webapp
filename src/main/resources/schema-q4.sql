CREATE TABLE funcao (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL UNIQUE
);

CREATE TABLE departamento (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL UNIQUE
);

CREATE TABLE colaborador (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL UNIQUE,
    idade INT NOT NULL,
    funcao_id BIGINT NOT NULL,
    CONSTRAINT ck_colaborador_idade CHECK (idade BETWEEN 18 AND 130),
    CONSTRAINT fk_colaborador_funcao FOREIGN KEY (funcao_id) REFERENCES funcao(id)
);

CREATE TABLE colaborador_departamento (
    colaborador_id BIGINT NOT NULL,
    departamento_id BIGINT NOT NULL,
    PRIMARY KEY (colaborador_id, departamento_id),
    CONSTRAINT fk_cd_colaborador FOREIGN KEY (colaborador_id) REFERENCES colaborador(id) ON DELETE CASCADE,
    CONSTRAINT fk_cd_departamento FOREIGN KEY (departamento_id) REFERENCES departamento(id)
);

INSERT INTO funcao (nome) VALUES
('Engenheiro de Software'),
('Programador'),
('Tech Lead'),
('QA'),
('Product Owner');

INSERT INTO departamento (nome) VALUES
('Produto A'),
('Produto B'),
('Sistemas Internos'),
('Clientes Internacionais');
