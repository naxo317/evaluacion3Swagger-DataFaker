CREATE TABLE nota(
                     id BIGINT NOT NULL AUTO_INCREMENT,
                     titulo VARCHAR(1000) NOT NULL,
                     contenido VARCHAR(10000) NOT NULL,
                     usuario_id BIGINT NOT NULL,

                     PRIMARY KEY(id),

                     CONSTRAINT fk_nota_usuario
                         FOREIGN KEY(usuario_id)
                             REFERENCES usuario(id)
);