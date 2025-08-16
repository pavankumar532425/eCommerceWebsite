-- Table: oauth2_registered_client
CREATE TABLE oauth2_registered_client (
                                          id VARCHAR(100) PRIMARY KEY,
                                          client_id VARCHAR(100) NOT NULL,
                                          client_id_issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                                          client_secret VARCHAR(200),
                                          client_secret_expires_at TIMESTAMP DEFAULT NULL,
                                          client_name VARCHAR(200) NOT NULL,
                                          client_authentication_methods VARCHAR(1000) NOT NULL,
                                          authorization_grant_types VARCHAR(1000) NOT NULL,
                                          redirect_uris VARCHAR(1000) DEFAULT NULL,
                                          post_logout_redirect_uris VARCHAR(1000) DEFAULT NULL,
                                          scopes VARCHAR(1000) NOT NULL,
                                          client_settings VARCHAR(2000) NOT NULL,
                                          token_settings VARCHAR(2000) NOT NULL
);

CREATE UNIQUE INDEX idx_oauth2_registered_client_client_id
    ON oauth2_registered_client(client_id);

------------------------------------------------------------

-- Table: oauth2_authorization
CREATE TABLE oauth2_authorization (
                                      id VARCHAR(100) PRIMARY KEY,
                                      registered_client_id VARCHAR(100) NOT NULL,
                                      principal_name VARCHAR(200) NOT NULL,
                                      authorization_grant_type VARCHAR(100) NOT NULL,
                                      authorized_scopes VARCHAR(1000) DEFAULT NULL,
                                      attributes TEXT DEFAULT NULL,
                                      state VARCHAR(500) DEFAULT NULL,
                                      authorization_code_value TEXT DEFAULT NULL,
                                      authorization_code_issued_at TIMESTAMP DEFAULT NULL,
                                      authorization_code_expires_at TIMESTAMP DEFAULT NULL,
                                      authorization_code_metadata TEXT DEFAULT NULL,
                                      access_token_value TEXT DEFAULT NULL,
                                      access_token_issued_at TIMESTAMP DEFAULT NULL,
                                      access_token_expires_at TIMESTAMP DEFAULT NULL,
                                      access_token_metadata TEXT DEFAULT NULL,
                                      access_token_type VARCHAR(100) DEFAULT NULL,
                                      access_token_scopes VARCHAR(1000) DEFAULT NULL,
                                      refresh_token_value TEXT DEFAULT NULL,
                                      refresh_token_issued_at TIMESTAMP DEFAULT NULL,
                                      refresh_token_expires_at TIMESTAMP DEFAULT NULL,
                                      refresh_token_metadata TEXT DEFAULT NULL,
                                      oidc_id_token_value TEXT DEFAULT NULL,
                                      oidc_id_token_issued_at TIMESTAMP DEFAULT NULL,
                                      oidc_id_token_expires_at TIMESTAMP DEFAULT NULL,
                                      oidc_id_token_metadata TEXT DEFAULT NULL
);

CREATE INDEX idx_oauth2_authorization_registered_client_id
    ON oauth2_authorization(registered_client_id);

------------------------------------------------------------

-- Table: oauth2_authorization_consent
CREATE TABLE oauth2_authorization_consent (
                                              registered_client_id VARCHAR(100) NOT NULL,
                                              principal_name VARCHAR(200) NOT NULL,
                                              authorities VARCHAR(1000) NOT NULL,
                                              PRIMARY KEY (registered_client_id, principal_name)
);

CREATE INDEX idx_oauth2_authorization_consent_principal_name
    ON oauth2_authorization_consent(principal_name);

------------------------------------------------------------

-- Table: oauth2_device_code (for Device Authorization Grant)
CREATE TABLE oauth2_device_code (
                                    id VARCHAR(100) PRIMARY KEY,
                                    device_code VARCHAR(100) NOT NULL,
                                    user_code VARCHAR(100) NOT NULL,
                                    principal_name VARCHAR(200) NOT NULL,
                                    authentication VARCHAR(5000) NOT NULL,
                                    registered_client_id VARCHAR(100) NOT NULL,
                                    issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                                    expires_at TIMESTAMP NOT NULL,
                                    last_checked_at TIMESTAMP DEFAULT NULL,
                                    status VARCHAR(100) NOT NULL
);

CREATE UNIQUE INDEX idx_oauth2_device_code_device_code
    ON oauth2_device_code(device_code);

CREATE UNIQUE INDEX idx_oauth2_device_code_user_code
    ON oauth2_device_code(user_code);
CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       username VARCHAR(100) NOT NULL UNIQUE,
                       email VARCHAR(200) UNIQUE,
                       password_hash VARCHAR(200) NOT NULL,
                       enabled BOOLEAN DEFAULT TRUE,
                       totp_secret VARCHAR(200),-- For MFA TOTP, optional
                       role varchar(200),
                       created_at TIMESTAMP WITH TIME ZONE DEFAULT now(),
                       last_login TIMESTAMP WITH TIME ZONE
);
