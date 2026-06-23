DROP DATABASE IF EXISTS hitea_score;
CREATE DATABASE hitea_score DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hitea_score;

CREATE TABLE major (
    id INT PRIMARY KEY AUTO_INCREMENT,
    major_name VARCHAR(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE clazz (
    id INT PRIMARY KEY AUTO_INCREMENT,
    major_id INT NOT NULL,
    class_name VARCHAR(30) NOT NULL,
    FOREIGN KEY (major_id) REFERENCES major(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE course (
    id INT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(50) NOT NULL,
    credit TINYINT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE sys_user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(30) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    real_name VARCHAR(20) NOT NULL,
    role TINYINT NOT NULL,
    clazz_id INT NULL,
    FOREIGN KEY (clazz_id) REFERENCES clazz(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE score (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    teacher_id INT NOT NULL,
    score DOUBLE,
    FOREIGN KEY (student_id) REFERENCES sys_user(id),
    FOREIGN KEY (course_id) REFERENCES course(id),
    FOREIGN KEY (teacher_id) REFERENCES sys_user(id),
    UNIQUE KEY uk_stu_course (student_id,course_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO major(major_name) VALUES
('计算机科学与技术'),
('软件工程'),
('电子信息工程');

INSERT INTO clazz(major_id,class_name) VALUES
(1,'计科2301'),
(1,'计科2302'),
(2,'软工2301'),
(2,'软工2302'),
(3,'电信2301'),
(3,'电信2302');

INSERT INTO course(course_name,credit) VALUES
('Java程序设计',4),
('高等数学',4),
('大学英语',3),
('数据结构',4),
('计算机网络',3),
('操作系统',4),
('电路原理',3),
('Python开发',3);

INSERT INTO sys_user(username,password,real_name,role,clazz_id) VALUES
('admin1','123456','超级管理员',0,NULL),
('admin2','123456','教务管理员',0,NULL),
('admin3','123456','系统维护员',0,NULL),
('tea01','123456','张老师',1,NULL),
('tea02','123456','李老师',1,NULL),
('tea03','123456','王老师',1,NULL),
('tea04','123456','刘老师',1,NULL),
('tea05','123456','陈老师',1,NULL),
('stu001','123456','张三',2,1),
('stu002','123456','李四',2,1),
('stu003','123456','王五',2,1),
('stu004','123456','赵六',2,1),
('stu005','123456','孙七',2,1),
('stu006','123456','周八',2,1),
('stu007','123456','吴九',2,1),
('stu008','123456','郑十',2,1),
('stu009','123456','钱十一',2,1),
('stu010','123456','冯十二',2,1),
('stu011','123456','朱一',2,2),
('stu012','123456','何二',2,2),
('stu013','123456','马三',2,2),
('stu014','123456','罗四',2,2),
('stu015','123456','胡五',2,2),
('stu016','123456','林六',2,2),
('stu017','123456','郭七',2,2),
('stu018','123456','梁八',2,2),
('stu019','123456','宋九',2,2),
('stu020','123456','唐十',2,2),
('stu021','123456','许一',2,3),
('stu022','123456','韩二',2,3),
('stu023','123456','邓三',2,3),
('stu024','123456','曹四',2,3),
('stu025','123456','彭五',2,3),
('stu026','123456','萧六',2,3),
('stu027','123456','蔡七',2,3),
('stu028','123456','潘八',2,3),
('stu029','123456','田九',2,3),
('stu030','123456','董十',2,3);

INSERT INTO score(student_id,course_id,teacher_id,score) VALUES
(1,1,1,88), (1,2,2,76), (1,3,3,92),
(2,1,1,75), (2,2,2,83), (2,4,4,69),
(3,1,1,90), (3,3,3,85), (3,5,5,78),
(4,2,2,66), (4,4,4,72), (4,6,1,81),
(5,1,1,82), (5,3,3,95), (5,7,2,77),
(6,2,2,89), (6,5,5,71), (6,8,3,84),
(7,4,4,79), (7,6,1,68), (7,1,1,91),
(8,3,3,85), (8,7,2,74), (8,2,2,80),
(9,5,5,63), (9,8,3,88), (9,4,4,75),
(10,6,1,93), (10,1,1,86), (10,3,3,72),
(11,1,1,78), (11,2,2,81), (11,4,4,90),
(12,3,3,84), (12,5,5,73), (12,7,2,67),
(13,2,2,92), (13,6,1,85), (13,8,3,79),
(14,4,4,70), (14,1,1,88), (14,3,3,94),
(15,5,5,81), (15,2,2,76), (15,6,1,83),
(16,7,2,69), (16,8,3,91), (16,1,1,74),
(17,3,3,87), (17,4,4,72), (17,5,5,80),
(18,6,1,90), (18,2,2,78), (18,7,2,86),
(19,1,1,83), (19,3,3,75), (19,8,3,92),
(20,4,4,66), (20,5,5,84), (20,2,2,79),
(21,1,1,85), (21,6,1,91), (21,3,3,73),
(22,2,2,77), (22,4,4,88), (22,7,2,65),
(23,3,3,94), (23,5,5,82), (23,8,3,76),
(24,4,4,71), (24,1,1,89), (24,2,2,80),
(25,5,5,83), (25,6,1,74), (25,3,3,90),
(26,7,2,68), (26,8,3,86), (26,1,1,79),
(27,2,2,92), (27,4,4,75), (27,5,5,81),
(28,3,3,87), (28,6,1,70), (28,7,2,84),
(29,1,1,76), (29,8,3,93), (29,4,4,82),
(30,2,2,88), (30,3,3,77), (30,5,5,85);