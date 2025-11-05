-- V2__criar_tabela_reclamacao.sql

-- OBS: Tive bastante problema com a criação de tabela através do db/migration no banco de dados SQL.
-- Especificamente o problema ocorria por causa de algum conflito com o 'flyway_schema_history"
-- Os testes feitos no meu PC atualmente estão funcionando OK.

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

-- Índices
CREATE INDEX IDX_RECLAMACAO_STATUS ON RECLAMACAO (STATUS);
CREATE INDEX IDX_RECLAMACAO_CONSUMIDOR ON RECLAMACAO (CONSUMIDOR_ID);
