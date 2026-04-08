-- schema.sql - Cria as tabelas

-- Tabela de usuários
CREATE TABLE IF NOT EXISTS tb_user (
                                       user_id VARCHAR(36) PRIMARY KEY,
    user_name VARCHAR(255) NOT NULL,
    user_email VARCHAR(255) NOT NULL UNIQUE,
    creation_ac TIMESTAMP,
    update_ac TIMESTAMP
    );

-- Tabela de músicas
CREATE TABLE IF NOT EXISTS tb_music (
                                        music_id VARCHAR(36) PRIMARY KEY,
    music_name VARCHAR(255) NOT NULL,
    music_album VARCHAR(255),
    music_author VARCHAR(255),
    music_type VARCHAR(100),
    music_year VARCHAR(4),
    creation_ac TIMESTAMP,
    update_ac TIMESTAMP
    );

-- Tabela de relacionamento (músicas favoritas)
CREATE TABLE IF NOT EXISTS user_favorite_musics (
                                                    user_id VARCHAR(36),
    music_id VARCHAR(36),
    FOREIGN KEY (user_id) REFERENCES tb_user(user_id),
    FOREIGN KEY (music_id) REFERENCES tb_music(music_id),
    PRIMARY KEY (user_id, music_id)
    );