
-- lanchefacil

DROP DATABASE IF EXISTS lanchefácil;
CREATE DATABASE lanchefácil;
USE lanchefácil;

CREATE TABLE Usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    login VARCHAR(45) UNIQUE NOT NULL,
    senha VARCHAR(255) NOT NULL,
    tipo_usuario ENUM('dono','funcionario','caixa') NOT NULL
);

CREATE TABLE Clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(45) NOT NULL,
    telefone VARCHAR(45)
);


CREATE TABLE Categorias (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nome_categoria VARCHAR(45) NOT NULL
);

CREATE TABLE Produtos (
    id_produto INT AUTO_INCREMENT PRIMARY KEY,
    nome_produto VARCHAR(100) NOT NULL,
    preco DECIMAL(10,2) NOT NULL,
    Categorias_id_categoria INT,
    FOREIGN KEY (Categorias_id_categoria)
        REFERENCES Categorias(id_categoria)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

CREATE TABLE Caixa (
    id_movimento INT AUTO_INCREMENT PRIMARY KEY,
    tipo_movimento ENUM('entrada','saida') NOT NULL,
    valor DECIMAL(10,2) NOT NULL,
    data_movimento DATETIME NOT NULL,
    descricao VARCHAR(100),
    Usuarios_id_usuario INT,
    FOREIGN KEY (Usuarios_id_usuario)
        REFERENCES Usuarios(id_usuario)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE Pedidos (
    id_pedido INT AUTO_INCREMENT PRIMARY KEY,
    data_pedido DATE NOT NULL,
    Clientes_id_cliente INT,
    Caixa_id_movimento INT,
    FOREIGN KEY (Clientes_id_cliente)
        REFERENCES Clientes(id_cliente)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    FOREIGN KEY (Caixa_id_movimento)
        REFERENCES Caixa(id_movimento)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

CREATE TABLE Itens_Pedidos (
    id_item INT AUTO_INCREMENT PRIMARY KEY,
    quantidade INT NOT NULL,
    preco_unitario DECIMAL(10,2) NOT NULL,
    Pedidos_id_pedido INT,
    Produtos_id_produto INT,
    FOREIGN KEY (Pedidos_id_pedido)
        REFERENCES Pedidos(id_pedido)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (Produtos_id_produto)
        REFERENCES Produtos(id_produto)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- Usuarios
INSERT INTO Usuarios (nome, login, senha, tipo_usuario) VALUES
('Carlos Silva', 'carlos', '1234', 'dono'),
('Fernanda Souza', 'fernanda', 'abcd', 'funcionario'),
('João Lima', 'joao', 'senha123', 'caixa'),
('Maria Torres', 'maria', 'teste', 'funcionario'),
('Paulo Henrique', 'paulo', '9876', 'caixa');

-- Clientes
INSERT INTO Clientes (nome, telefone) VALUES
('Ana Costa', '9999-1111'),
('Lucas Prado', '9888-2222'),
('Bruna Melo', '9777-3333'),
('Ricardo Alves', '9666-4444'),
('Jéssica Lima', '9555-5555');

-- Categorias
INSERT INTO Categorias (nome_categoria) VALUES
('Lanches'),
('Bebidas'),
('Sobremesas'),
('Acompanhamentos'),
('Combos');

-- Produtos
INSERT INTO Produtos (nome_produto, preco, Categorias_id_categoria) VALUES
('X-Burger', 15.00, 1),
('Coca-Cola Lata', 6.00, 2),
('Batata Frita', 8.00, 4),
('Combo X-Burger + Refri', 20.00, 5),
('Sorvete', 10.00, 3);

-- Caixa
INSERT INTO Caixa (tipo_movimento, valor, data_movimento, descricao, Usuarios_id_usuario) VALUES
('entrada', 50.00, NOW(), 'Venda de lanches', 3),
('saida', 20.00, NOW(), 'Compra de insumos', 2),
('entrada', 30.00, NOW(), 'Venda de bebidas', 5),
('entrada', 40.00, NOW(), 'Venda combo', 3),
('saida', 10.00, NOW(), 'Troco de caixa', 1);

-- Pedidos
INSERT INTO Pedidos (data_pedido, Clientes_id_cliente, Caixa_id_movimento) VALUES
('2025-10-18', 1, 1),
('2025-10-18', 2, 3),
('2025-10-19', 3, 4),
('2025-10-19', 4, 1),
('2025-10-20', 5, 4);

-- Itens_Pedidos
INSERT INTO Itens_Pedidos (quantidade, preco_unitario, Pedidos_id_pedido, Produtos_id_produto) VALUES
(2, 15.00, 1, 1),
(1, 6.00, 1, 2),
(3, 8.00, 2, 3),
(2, 20.00, 3, 4),
(1, 10.00, 4, 5);

