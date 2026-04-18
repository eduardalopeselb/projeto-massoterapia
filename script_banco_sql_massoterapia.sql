USE pacientesmassoterapia;
SHOW tables;
DESCRIBE pacientes;

ALTER TABLE pacientes ADD data_sessao VARCHAR(20);

ALTER TABLE pacientes ADD valor_sessao VARCHAR(20);

ALTER TABLE pacientes ADD anamnese TEXT;

SELECT * FROM pacientes;

DELETE FROM pacientes WHERE id = 8;

ALTER TABLE pacientes AUTO_INCREMENT = 8;