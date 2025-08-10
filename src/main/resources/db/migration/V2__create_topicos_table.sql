CREATE TABLE topicos (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    mensagem TEXT NOT NULL,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'ABERTO' CHECK (status IN ('ABERTO', 'RESPONDIDO', 'FECHADO', 'SOLUCIONADO')),
    ativo BOOLEAN DEFAULT TRUE,
    curso VARCHAR(100) NOT NULL,
    autor_id BIGINT NOT NULL,
    FOREIGN KEY (autor_id) REFERENCES usuarios(id)
);

-- Índices para otimizar consultas
CREATE INDEX idx_topicos_autor ON topicos(autor_id);
CREATE INDEX idx_topicos_status ON topicos(status);
CREATE INDEX idx_topicos_curso ON topicos(curso);
CREATE INDEX idx_topicos_data_criacao ON topicos(data_criacao);
CREATE INDEX idx_topicos_titulo_mensagem ON topicos(titulo, mensagem);

-- Constraint única para título e mensagem
CREATE UNIQUE INDEX idx_topicos_titulo_mensagem_unique ON topicos(titulo, mensagem) WHERE ativo = TRUE;
