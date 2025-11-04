-- V1__criar_tabela_reclamacao.sql

-- Criação da Sequence para o ID
CREATE SEQUENCE reclamacao_seq START WITH 1 INCREMENT BY 1;

-- Criação da Tabela Reclamação
CREATE TABLE RECLAMACAO (
                            ID NUMBER(19,0) NOT NULL,
                            TITULO VARCHAR2(255) NOT NULL,
                            DESCRICAO VARCHAR2(4000) NOT NULL,
                            STATUS VARCHAR2(50) NOT NULL,
                            DATA_CRIACAO DATE NOT NULL,
                            CONSUMIDOR_ID VARCHAR2(255) NOT NULL,
                            PRIMARY KEY (ID)
);

-- Índices (Opcional, mas boa prática)
CREATE INDEX IDX_RECLAMACAO_STATUS ON RECLAMACAO (STATUS);
CREATE INDEX IDX_RECLAMACAO_CONSUMIDOR ON RECLAMACAO (CONSUMIDOR_ID);
