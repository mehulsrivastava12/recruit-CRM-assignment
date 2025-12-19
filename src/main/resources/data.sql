------------------------------------------------
-- Departments
------------------------------------------------
INSERT INTO departments(id, name, budget) VALUES (1,'IT',150000);
INSERT INTO departments(id, name, budget) VALUES (2,'HR',70000);
INSERT INTO departments(id, name, budget) VALUES (3,'Finance',120000);
INSERT INTO departments(id, name, budget) VALUES (4,'Operations',100000);
INSERT INTO departments(id, name, budget) VALUES (5,'IT Support',80000);
INSERT INTO departments(id, name, budget) VALUES (6,'Human Resource Services',60000);

------------------------------------------------
-- Employees
------------------------------------------------
INSERT INTO employees(id, name, email, date_of_joining, salary, department_id)
VALUES (1,'John Doe','john@company.com','2020-01-10',70000,1);

INSERT INTO employees(id, name, email, date_of_joining, salary, department_id)
VALUES (2,'Jane Smith','jane@company.com','2021-03-20',80000,2);

INSERT INTO employees(id, name, email, date_of_joining, salary, department_id)
VALUES (3,'Mike Johnson','mike@company.com','2019-08-15',95000,1);

INSERT INTO employees(id, name, email, date_of_joining, salary, department_id)
VALUES (4,'Sarah Lee','sarah@company.com','2022-01-10',65000,5);

INSERT INTO employees(id, name, email, date_of_joining, salary, department_id)
VALUES (5,'David Clark','david@company.com','2018-05-05',110000,3);

INSERT INTO employees(id, name, email, date_of_joining, salary, department_id)
VALUES (6,'Emma Watson','emma@company.com','2023-02-02',60000,6);

INSERT INTO employees(id, name, email, date_of_joining, salary, department_id)
VALUES (7,'Robert Brown','robert@company.com','2017-07-07',130000,4);

INSERT INTO employees(id, name, email, date_of_joining, salary, department_id)
VALUES (8,'Olivia White','olivia@company.com','2020-11-11',78000,1);

------------------------------------------------
-- Projects
------------------------------------------------
INSERT INTO projects(id, name, start_date, end_date, department_id)
VALUES (1,'Project Alpha','2024-01-01','2024-12-31',1);

INSERT INTO projects(id, name, start_date, end_date, department_id)
VALUES (2,'Payment Platform','2023-01-01','2025-12-31',1);

INSERT INTO projects(id, name, start_date, end_date, department_id)
VALUES (3,'HR Portal Upgrade','2024-03-01','2024-10-30',2);

INSERT INTO projects(id, name, start_date, end_date, department_id)
VALUES (4,'Finance Ledger Automation','2023-06-01','2024-12-01',3);

INSERT INTO projects(id, name, start_date, end_date, department_id)
VALUES (5,'Operations Dashboard','2024-02-10','2024-12-31',4);

INSERT INTO projects(id, name, start_date, end_date, department_id)
VALUES (6,'IT Infrastructure Revamp','2024-01-15','2025-01-15',5);

------------------------------------------------
-- Employee Projects (Many to Many)
------------------------------------------------
INSERT INTO employee_project(employee_id, project_id) VALUES (1,1);
INSERT INTO employee_project(employee_id, project_id) VALUES (1,2);
INSERT INTO employee_project(employee_id, project_id) VALUES (2,3);
INSERT INTO employee_project(employee_id, project_id) VALUES (3,1);
INSERT INTO employee_project(employee_id, project_id) VALUES (3,2);
INSERT INTO employee_project(employee_id, project_id) VALUES (4,6);
INSERT INTO employee_project(employee_id, project_id) VALUES (5,4);
INSERT INTO employee_project(employee_id, project_id) VALUES (6,3);
INSERT INTO employee_project(employee_id, project_id) VALUES (7,5);
INSERT INTO employee_project(employee_id, project_id) VALUES (8,1);


------------------------------------------------
-- Performance Reviews
------------------------------------------------
-- John Doe
INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (1,1,'2025-01-01',4,'Good Performance');

INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (2,1,'2024-06-01',5,'Excellent');

INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (3,1,'2025-01-01',3,'Average');

INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (4,1,'2025-05-01',3,'Great work');

-- Jane Smith
INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (5,2,'2024-02-01',5,'Outstanding');

INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (6,2,'2024-07-01',4,'Very Good');

-- Mike Johnson
INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (7,3,'2024-03-10',3,'Satisfactory');

INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (8,3,'2025-01-01',5,'Top Performer');

-- Emma Watson
INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (9,6,'2024-06-20',4,'Good Work');

-- Robert Brown
INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (10,7,'2024-01-01',5,'Excellent');

-- Olivia White
INSERT INTO performance_reviews(id, employee_id, review_date, score, review_comments)
VALUES (11,8,'2024-04-20',4,'Good');
