insert into t_user (id, currency, email, first_name, last_name, password, username)
values (1, 'BYN', 'babanin.dima@gmail.com', 'Dmitry', 'Babanin',
        '$2a$10$DeXuzTn2Nihlf84uWP9hxegs84tdJILJqLb6jLWqiYtAmRfADpcGm', 'admin');
insert into user_role (user_id, roles)
values (1, 'ADMIN');
insert into t_user (id, currency, email, first_name, last_name, password, username)
values (2, 'BYN', 'test@test.com', 'Test', 'User',
        '$2a$10$EYRYOP3kjRBqgiwMym0su.buUijyBeEc.bBEoe5lbQyGOHEcQRUhO', 'test');
insert into user_role (user_id, roles)
values (2, 'USER');