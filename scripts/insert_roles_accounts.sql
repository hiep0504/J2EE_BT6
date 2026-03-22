-- Insert roles
INSERT INTO roles (id, name) VALUES (1, 'ADMIN') ON DUPLICATE KEY UPDATE name = 'ADMIN';
INSERT INTO roles (id, name) VALUES (2, 'USER') ON DUPLICATE KEY UPDATE name = 'USER';

-- Insert accounts (passwords should be bcrypt hashes). Replace <bcrypt_hash> with actual hashes if needed.
INSERT INTO accounts (id, login_name, password) VALUES (1, 'admin', '<bcrypt_hash_for_admin123>') ON DUPLICATE KEY UPDATE login_name='admin';
INSERT INTO accounts (id, login_name, password) VALUES (2, 'user', '<bcrypt_hash_for_123456>') ON DUPLICATE KEY UPDATE login_name='user';

-- Map accounts to roles in join table
INSERT INTO account_role (account_id, role_id) VALUES (1, 1) ON DUPLICATE KEY UPDATE role_id=1;
INSERT INTO account_role (account_id, role_id) VALUES (2, 2) ON DUPLICATE KEY UPDATE role_id=2;
