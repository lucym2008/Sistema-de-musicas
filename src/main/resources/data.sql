-- data.sql para MySQL com binary(16)
INSERT INTO tb_user (user_id, user_name, user_email, creation_ac, update_ac) VALUES
                                                                                 (0x111E4567E89B12D3A456426614174001, 'João Silva', 'joao.silva@email.com', NOW(), NOW()),
                                                                                 (0x222E4567E89B12D3A456426614174002, 'Maria Santos', 'maria.santos@email.com', NOW(), NOW()),
                                                                                 (0x333E4567E89B12D3A456426614174003, 'Pedro Costa', 'pedro.costa@email.com', NOW(), NOW()),
                                                                                 (0x444E4567E89B12D3A456426614174004, 'Ana Oliveira', 'ana.oliveira@email.com', NOW(), NOW()),
                                                                                 (0x555E4567E89B12D3A456426614174005, 'Carlos Lima', 'carlos.lima@email.com', NOW(), NOW());

INSERT INTO tb_music (music_id, music_name, music_album, music_author, music_type, music_year, creation_ac, update_ac) VALUES
                                                                                                                           (0x111E4567E89B12D3A456426614174101, 'Bohemian Rhapsody', 'A Night at the Opera', 'Queen', 'Rock', '1975', NOW(), NOW()),
                                                                                                                           (0x222E4567E89B12D3A456426614174102, 'Shape of You', 'Divide', 'Ed Sheeran', 'Pop', '2017', NOW(), NOW()),
                                                                                                                           (0x333E4567E89B12D3A456426614174103, 'Imagine', 'Imagine', 'John Lennon', 'Rock', '1971', NOW(), NOW());