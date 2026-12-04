-- Banco do Trendelos (gerado a partir das entidades do backend)
CREATE DATABASE IF NOT EXISTS trendelos CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE trendelos;

CREATE TABLE IF NOT EXISTS cliente (
  id_cliente    BIGINT AUTO_INCREMENT PRIMARY KEY,
  nome          VARCHAR(150) NOT NULL,
  cpf           VARCHAR(14)  NOT NULL UNIQUE,
  telefone      VARCHAR(20)  NOT NULL,
  email         VARCHAR(150) NOT NULL UNIQUE,
  data_cadastro DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS plano (
  id_plano     BIGINT AUTO_INCREMENT PRIMARY KEY,
  nome         VARCHAR(50) NOT NULL UNIQUE,
  descricao    TEXT,
  valor_mensal DECIMAL(10,2) NOT NULL,
  ativo        BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS unidade (
  id_unidade BIGINT AUTO_INCREMENT PRIMARY KEY,
  nome       VARCHAR(100) NOT NULL,
  bairro     VARCHAR(100),
  endereco   VARCHAR(200),
  cidade     VARCHAR(100),
  estado     VARCHAR(2)
);

CREATE TABLE IF NOT EXISTS matricula (
  id_matricula BIGINT AUTO_INCREMENT PRIMARY KEY,
  id_cliente   BIGINT NOT NULL,
  id_plano     BIGINT NOT NULL,
  id_unidade   BIGINT NOT NULL,
  data_inicio  DATE NOT NULL,
  data_fim     DATE,
  status       VARCHAR(255) NOT NULL DEFAULT 'Pendente',
  FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente),
  FOREIGN KEY (id_plano)   REFERENCES plano(id_plano),
  FOREIGN KEY (id_unidade) REFERENCES unidade(id_unidade)
);

CREATE TABLE IF NOT EXISTS categoria (
  id_categoria BIGINT AUTO_INCREMENT PRIMARY KEY,
  nome         VARCHAR(80) NOT NULL UNIQUE,
  descricao    TEXT
);

CREATE TABLE IF NOT EXISTS produto (
  id_produto   BIGINT AUTO_INCREMENT PRIMARY KEY,
  id_categoria BIGINT,
  nome         VARCHAR(160) NOT NULL,
  descricao    TEXT,
  preco        DECIMAL(10,2) NOT NULL,
  estoque      INT DEFAULT 0,
  imagem       VARCHAR(255),
  ativo        BOOLEAN DEFAULT TRUE,
  FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria)
);

CREATE TABLE IF NOT EXISTS pedido (
  id_pedido        BIGINT AUTO_INCREMENT PRIMARY KEY,
  id_cliente       BIGINT NOT NULL,
  data_pedido      DATETIME DEFAULT CURRENT_TIMESTAMP,
  endereco_entrega VARCHAR(255) NOT NULL,
  cep              VARCHAR(9) NOT NULL,
  valor_produtos   DECIMAL(10,2),
  valor_entrega    DECIMAL(10,2),
  valor_total      DECIMAL(10,2),
  status           VARCHAR(255) NOT NULL DEFAULT 'Aguardando pagamento',
  FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente)
);

CREATE TABLE IF NOT EXISTS item_pedido (
  id_item        BIGINT AUTO_INCREMENT PRIMARY KEY,
  id_pedido      BIGINT NOT NULL,
  id_produto     BIGINT NOT NULL,
  quantidade     INT NOT NULL,
  preco_unitario DECIMAL(10,2) NOT NULL,
  subtotal       DECIMAL(10,2) NOT NULL,
  FOREIGN KEY (id_pedido)  REFERENCES pedido(id_pedido),
  FOREIGN KEY (id_produto) REFERENCES produto(id_produto)
);

CREATE TABLE IF NOT EXISTS pagamento (
  id_pagamento         BIGINT AUTO_INCREMENT PRIMARY KEY,
  id_cliente           BIGINT NOT NULL,
  id_pedido            BIGINT,
  id_matricula         BIGINT,
  tipo                 VARCHAR(255) NOT NULL,
  forma_pagamento      VARCHAR(255) NOT NULL,
  valor                DECIMAL(10,2) NOT NULL,
  data_pagamento       DATETIME DEFAULT CURRENT_TIMESTAMP,
  status               VARCHAR(255) NOT NULL DEFAULT 'Pendente',
  referencia_transacao VARCHAR(150),
  FOREIGN KEY (id_cliente)   REFERENCES cliente(id_cliente),
  FOREIGN KEY (id_pedido)    REFERENCES pedido(id_pedido),
  FOREIGN KEY (id_matricula) REFERENCES matricula(id_matricula)
);

-- Dados iniciais (mesmos nomes usados no site)
INSERT IGNORE INTO plano (nome, valor_mensal, ativo) VALUES
  ('Básico', 69.90, TRUE), ('Premium', 99.90, TRUE), ('Família', 149.90, TRUE);

INSERT INTO unidade (nome, cidade, estado)
SELECT * FROM (
  SELECT 'Barra Funda' AS nome, 'São Paulo' AS cidade, 'SP' AS estado UNION ALL
  SELECT 'Barueri',      'Barueri',   'SP' UNION ALL
  SELECT 'Brás',         'São Paulo', 'SP' UNION ALL
  SELECT 'Diadema',      'Diadema',   'SP' UNION ALL
  SELECT 'Santo Amaro',  'São Paulo', 'SP' UNION ALL
  SELECT 'Cotia',        'Cotia',     'SP' UNION ALL
  SELECT 'Mooca',        'São Paulo', 'SP' UNION ALL
  SELECT 'Vila Mariana', 'São Paulo', 'SP'
) novas
WHERE NOT EXISTS (SELECT 1 FROM unidade);

INSERT IGNORE INTO categoria (nome) VALUES
  ('Blusas'), ('Fones'), ('Garrafas'), ('Suplementos'), ('Toalhas');
