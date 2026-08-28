CREATE TABLE public.user (
                               user_id uuid DEFAULT gen_random_uuid() NOT NULL,
                               is_active bool DEFAULT false NULL,
                               username varchar(100) NOT NULL,
                               CONSTRAINT users_pkey PRIMARY KEY (user_id)
);

CREATE TABLE chat (
                             id uuid DEFAULT gen_random_uuid() NOT NULL,
                             title varchar(100) NULL,
                             is_group bool DEFAULT false NOT NULL,
                             role varchar(20) DEFAULT 'guest'::character varying NOT NULL,
                             CONSTRAINT chats_pkey PRIMARY KEY (id)
);

CREATE TABLE message (
                                message_id uuid DEFAULT gen_random_uuid() NOT NULL,
                                chat_id uuid NOT NULL,
                                user_id uuid NULL,
                                content text NOT NULL,
                                created_at timestamptz DEFAULT CURRENT_TIMESTAMP NULL,
                                CONSTRAINT messages_pkey PRIMARY KEY (message_id),
                                CONSTRAINT messages_chat_id_fkey FOREIGN KEY (chat_id) REFERENCES chat(id) ON DELETE CASCADE,
                                CONSTRAINT messages_user_id_fkey FOREIGN KEY (user_id) REFERENCES "user"(user_id) ON DELETE SET NULL
);

CREATE TABLE chat_member (
                                    id uuid DEFAULT gen_random_uuid() NOT NULL,
                                    chat_id uuid NOT NULL,
                                    user_id uuid NOT NULL,
                                    joined_at timestamptz DEFAULT CURRENT_TIMESTAMP NULL,
                                    CONSTRAINT chat_members_pkey PRIMARY KEY (chat_id, user_id),
                                    CONSTRAINT chat_members_chat_id_fkey FOREIGN KEY (chat_id) REFERENCES chat(id) ON DELETE CASCADE,
                                    CONSTRAINT chat_members_user_id_fkey FOREIGN KEY (user_id) REFERENCES "user"(user_id) ON DELETE CASCADE
);

CREATE TABLE public.auth_credentials (
                                         credential_id uuid NOT NULL,
                                         login varchar(50) NOT NULL,
                                         password_hash varchar(255) NOT NULL,
                                         email varchar(100) NOT NULL,
                                         CONSTRAINT auth_credentials_pk PRIMARY KEY (credential_id),
                                         CONSTRAINT email_unique UNIQUE (email),
                                         CONSTRAINT login_unique UNIQUE (login),
                                         CONSTRAINT auth_credentials_user_fk FOREIGN KEY (credential_id) REFERENCES "user"(user_id) ON DELETE CASCADE
);
