CREATE TABLE tb_mbr (
	seq_mbr BIGINT NOT NULL AUTO_INCREMENT,
	email VARCHAR(32) NOT NULL,
	passwd VARCHAR(128) NOT NULL,
	nm_nick VARCHAR(32) NULL,
	dt_reg DATETIME NOT NULL
	PRIMARY KEY (seq_mbr),
	UNIQUE INDEX uk_email (email)
)
;

CREATE TABLE tb_post (
	seq_post BIGINT NOT NULL AUTO_INCREMENT,
	title VARCHAR(64) NULL,
	content VARCHAR(1024) NULL,
	dt_reg DATETIME NOT NULL,
	register BIGINT NOT NULL,
	dt_upt DATETIME NULL,
	updater BIGINT NULL,
	PRIMARY KEY (seq_post),
	INDEX ix_register (register),
	CONSTRAINT fk_register FOREIGN KEY (register) REFERENCES tb_mbr (seq_mbr)
);
