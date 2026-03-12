CREATE TABLE IF NOT EXISTS categories (
                                          idCat INT PRIMARY KEY AUTO_INCREMENT,
                                          cat VARCHAR(100) NOT NULL
    );

CREATE TABLE IF NOT EXISTS users (
                                     id INT PRIMARY KEY AUTO_INCREMENT,
                                     email VARCHAR(150) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    zip VARCHAR(10),
    city VARCHAR(100),
    tel VARCHAR(20),
    password VARCHAR(30)
    );

CREATE TABLE IF NOT EXISTS articles (
                                        codeArticle INT PRIMARY KEY AUTO_INCREMENT,
                                        designation VARCHAR(255) NOT NULL,
    prix DECIMAL(10,2) NOT NULL,
    stock INT DEFAULT 0,
    categorie INT,
    photo VARCHAR(255),
    title VARCHAR(30),
    author VARCHAR(30),
    FOREIGN KEY (categorie) REFERENCES categories(idCat)
    );

CREATE TABLE IF NOT EXISTS commandes (
                                         numCommande INT PRIMARY KEY AUTO_INCREMENT,
                                         dateCommande DATE NOT NULL,
                                         idClient INT,
                                         FOREIGN KEY (idClient) REFERENCES users(id)
    );

CREATE TABLE IF NOT EXISTS lignescommande (
                                              numCommande INT NOT NULL,
                                              codeArticle INT NOT NULL,
                                              qteCde INT NOT NULL,
                                              PRIMARY KEY (numCommande, codeArticle),
    FOREIGN KEY (numCommande) REFERENCES commandes(numCommande),
    FOREIGN KEY (codeArticle) REFERENCES articles(codeArticle)
    );