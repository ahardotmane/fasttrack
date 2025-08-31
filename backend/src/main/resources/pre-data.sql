insert into plan (airports, price_adult, price_minor, price_baby, code)
values ('AGA,FEZ,TNG,CMN,RAK,RBA',450,225,0,'LOUNGE');

INSERT INTO plan (airports, price_adult, price_minor, price_baby, code)
VALUES ('AGA,FEZ,TNG', 900, 450, 0, 'FAST_TRACK');
INSERT INTO plan (airports, price_adult, price_minor, price_baby, code)
VALUES ('CMN', 1050, 525, 0, 'FAST_TRACK');
INSERT INTO plan (airports, price_adult, price_minor, price_baby, code)
VALUES ('RAK', 1150, 575, 0, 'FAST_TRACK');
INSERT INTO plan (airports, price_adult, price_minor, price_baby, code)
VALUES ('RBA', 1000, 500, 0, 'FAST_TRACK');

INSERT INTO plan (airports, price_adult, price_minor, price_baby, code)
VALUES ('AGA,FEZ,TNG', 1050, 525, 0, 'MEET_GREET');
INSERT INTO plan (airports, price_adult, price_minor, price_baby, code)
VALUES ('CMN', 1250, 625, 0, 'MEET_GREET');
INSERT INTO plan (airports, price_adult, price_minor, price_baby, code)
VALUES ('RAK', 1650, 825, 0, 'MEET_GREET');
INSERT INTO plan (airports, price_adult, price_minor, price_baby, code)
VALUES ('RBA', 1200, 600, 0, 'MEET_GREET');


INSERT INTO privilege (id, code, name) VALUES
(1, 'OPEN_TICKET', 'Opening Ticket'),
(2, 'MANAGE_TICKET', 'Manage Ticket'),
(3, 'MANAGE_BLOGS', 'Manage Blogs'),
(4, 'DELETE_BLOGS', 'Delete Blogs'),
(5, 'VIEW_STATISTICS', 'View Statistics'),
(6, 'MANAGE_SETTINGS', 'Manage Settings'),
(7, 'VIEW_CURRENCY_EXCHANGE', 'View Currency Exchange'),
(8, 'MANAGE_REVIEWS', 'Manage Reviews'),
(9, 'MANAGE_FILES', 'Manage Files'),
(10, 'MANAGE_USERS', 'Manage Users'),
(11, 'MANAGE_ROLES', 'Manage Roles'),
(12, 'MANAGE_BOOKING', 'Manage Booking'),
(13, 'RESERVE_BOOKING', 'Reserve Booking'),
(14, 'EMAIL_MARKETING', 'Email Marketing');

/*PW: 'pMQ|hfM0p{ur' */
INSERT INTO user(id,active, email, firstname, lastname, password) 
VALUES (1,true,'admin@fasttrack.com','Admin','Admin','$2b$10$G1uOVpQaoO5yJSMY0VduyOvN3Gel1SS5TQDsWk8pVo39hmjtd0i5.')


INSERT INTO role( id, code, name, touchable)
VALUES (1,'FT_ADMIN','Admin',false), (2,'FT_USER','User',false);

INSERT INTO users_roles(roles_id, user_id) VALUES (1,1);

INSERT INTO roles_privileges (privileges_id, role_id) VALUES
(1, 1), (2, 1), (3, 1), (4, 1), (5, 1), (6, 1), (7, 1), (8, 1), (9, 1),
(10, 1), (11, 1), (12, 1), (13, 1), (14, 1);

INSERT INTO roles_privileges (privileges_id, role_id) VALUES
(1, 2), (13, 2);