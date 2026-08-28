alter table chat drop column "role";

alter table chat_member add role varchar(20) DEFAULT 'guest'::character varying NOT NULL;
