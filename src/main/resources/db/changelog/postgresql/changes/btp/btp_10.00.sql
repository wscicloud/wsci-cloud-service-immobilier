--liquibase formatted sql

--changeset syao:2026-11-25_00 context:10.00 labels:projet-client
alter table immobilier.btp_projet add column client_id bigint;
alter table immobilier.btp_projet add column client_login varchar(32);
--alter table immobilier.btp_projet add column client_nom varchar(255);
alter table immobilier.btp_projet add column client_prenoms varchar(255);
alter table immobilier.btp_projet add column client_telephone varchar(32);
alter table immobilier.btp_projet add column client_email varchar(255);

--changeset syao:2026-11-25_01 context:10.00 labels:projet-client
create index if not exists idx_btp_projet_client_id on immobilier.btp_projet (client_id);
create index if not exists idx_btp_projet_client_login on immobilier.btp_projet (client_login);
create index if not exists idx_btp_projet_client_nom on immobilier.btp_projet (client_nom);
create index if not exists idx_btp_projet_client_prenoms on immobilier.btp_projet (client_prenoms);

--changeset syao:2026-11-25_02 context:10.00 labels:projet-client
alter table immobilier.btp_projet add column client_type_id bigint;
alter table immobilier.btp_projet add column client_type_libelle varchar(255);
alter table immobilier.btp_projet add column client_type_valeur varchar(255);

---changeset syao:2026-11-25_03 context:10.00 labels:projet-client
alter table immobilier.btp_projet add column societe_general_id bigint;

---changeset syao:2026-11-25_04 context:10.00 labels:projet-client
alter table immobilier.btp_projet drop column devise;
alter table immobilier.btp_projet drop column statut;

--changeset syao:2026-11-29_00 context:v10.00 labels:create-devis
alter table immobilier.btp_devis add column statut_id bigint;
alter table immobilier.btp_devis add column statut_valeur varchar(100);
alter table immobilier.btp_devis add column statut_libelle varchar(100);

--changeset syao:2026-11-29_01 context:v10.00 labels:create-devis
alter table immobilier.btp_devis drop column statut;

--changeset syao:2026-12-02_00 context:v10.00 labels:create-devis
alter table immobilier.btp_projet drop column code_projet;


