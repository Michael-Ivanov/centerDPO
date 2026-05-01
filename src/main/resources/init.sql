-- Создание таблиц БД centerDPO

-- Таблица ролей
DROP TABLE IF EXISTS roles CASCADE;
CREATE TABLE roles (
    id SERIAL PRIMARY KEY,
    name VARCHAR(20) UNIQUE NOT NULL,
    description TEXT
);

-- Таблица пользователей системы
DROP TABLE IF EXISTS users CASCADE;
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    login VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(64) NOT NULL,
    role_id INT REFERENCES roles(id) NOT NULL
);

-- Таблица программ обучения (создаётся первой из-за foreign keys)
DROP TABLE IF EXISTS programs CASCADE;
CREATE TABLE programs (
    id SERIAL PRIMARY KEY,
    code VARCHAR(20) UNIQUE NOT NULL,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    duration_months INT CHECK (duration_months > 0)
);

-- Таблица преподавателей
DROP TABLE IF EXISTS teachers CASCADE;
CREATE TABLE teachers (
    id SERIAL PRIMARY KEY,
    last_name VARCHAR(50) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    middle_name VARCHAR(50),
    birth_date DATE CHECK (birth_date <= CURRENT_DATE),
    gender VARCHAR(1) CHECK (gender IN ('М', 'Ж')),
    phone VARCHAR(20),
    email VARCHAR(100),
    teacher_id VARCHAR(20) UNIQUE NOT NULL,
    position VARCHAR(100)
);

-- Таблица студентов
DROP TABLE IF EXISTS students CASCADE;
CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    last_name VARCHAR(50) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    middle_name VARCHAR(50),
    birth_date DATE CHECK (birth_date <= CURRENT_DATE),
    gender VARCHAR(1) CHECK (gender IN ('М', 'Ж')),
    phone VARCHAR(20),
    email VARCHAR(100),
    student_id VARCHAR(20) UNIQUE NOT NULL,
    "group" VARCHAR(20),
    program_id INT REFERENCES programs(id)
);

-- Таблица курсов
DROP TABLE IF EXISTS courses CASCADE;
CREATE TABLE courses (
    id SERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    hours INT CHECK (hours > 0),
    teacher_id INT REFERENCES teachers(id),
    program_id INT REFERENCES programs(id)
);

-- Таблица зачислений студентов на программы
DROP TABLE IF EXISTS enrollments CASCADE;
CREATE TABLE enrollments (
    id SERIAL PRIMARY KEY,
    student_id INT REFERENCES students(id) NOT NULL,
    program_id INT REFERENCES programs(id) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE,
    status VARCHAR(20) DEFAULT 'обучается' CHECK (status IN ('обучается', 'отчислен', 'закончил'))
);

-- Таблица назначений преподавателей на курсы
DROP TABLE IF EXISTS teaching_assignments CASCADE;
CREATE TABLE teaching_assignments (
    id SERIAL PRIMARY KEY,
    teacher_id INT REFERENCES teachers(id) NOT NULL,
    course_id INT REFERENCES courses(id) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE,
    status VARCHAR(20) DEFAULT 'ведёт' CHECK (status IN ('ведёт', 'завершено'))
);

-- Создание ролей PostgreSQL
DROP ROLE IF EXISTS student;
DROP ROLE IF EXISTS admin;
CREATE ROLE student WITH LOGIN PASSWORD '123';
CREATE ROLE admin WITH LOGIN PASSWORD 'abc';

-- Права для роли student (ограниченный доступ)
GRANT SELECT, INSERT, UPDATE, DELETE ON students TO student;
GRANT USAGE ON SEQUENCE students_id_seq TO student;
GRANT SELECT, INSERT, UPDATE, DELETE ON courses TO student;
GRANT USAGE ON SEQUENCE courses_id_seq TO student;
GRANT SELECT ON roles TO student;
GRANT SELECT ON users TO student;

-- Права для роли admin (полный доступ)
GRANT ALL PRIVILEGES ON students TO admin;
GRANT ALL PRIVILEGES ON teachers TO admin;
GRANT ALL PRIVILEGES ON programs TO admin;
GRANT ALL PRIVILEGES ON courses TO admin;
GRANT ALL PRIVILEGES ON users TO admin;
GRANT ALL PRIVILEGES ON roles TO admin;
GRANT ALL PRIVILEGES ON enrollments TO admin;
GRANT ALL PRIVILEGES ON teaching_assignments TO admin;
GRANT USAGE ON ALL SEQUENCES IN SCHEMA public TO admin;

-- Вставка тестовых данных: программы (3 записи для init.sql, остальные в CSV)
INSERT INTO programs (code, name, description, duration_months) VALUES
    ('09.02.07', 'Информационные системы и программирование', 'Подготовка специалистов по разработке ИС', 36),
    ('09.02.01', 'Компьютерные системы и комплексы', 'Подготовка специалистов по обслуживанию КС', 34),
    ('09.02.06', 'Сетевое и системное администрирование', 'Подготовка администраторов сетей', 36);

-- Вставка тестовых данных: преподаватели (3 записи для init.sql, остальные в CSV)
INSERT INTO teachers (last_name, first_name, middle_name, birth_date, gender, phone, email, teacher_id, position) VALUES
    ('Соколова', 'Наталья', 'Александровна', '1985-03-10', 'Ж', '+79006667788', 'sokolova@edu.ru', 'ПР-001', 'Преподаватель'),
    ('Кузнецов', 'Олег', 'Игоревич', '1980-06-25', 'М', '+79007778899', 'kuznetsov@edu.ru', 'ПР-002', 'Старший преподаватель'),
    ('Волкова', 'Татьяна', 'Николаевна', '1975-12-01', 'Ж', '+79008889900', 'volkova@edu.ru', 'ПР-003', 'Доцент');

-- Вставка тестовых данных: студенты (3 записи для init.sql, остальные в CSV)
INSERT INTO students (last_name, first_name, middle_name, birth_date, gender, phone, email, student_id, "group", program_id) VALUES
    ('Иванов', 'Иван', 'Иванович', '2003-05-15', 'М', '+79001112233', 'ivanov@mail.ru', 'ИВТ-001', 'ИСП-221', 1),
    ('Петрова', 'Мария', 'Сергеевна', '2004-02-20', 'Ж', '+79002223344', 'petrova@mail.ru', 'ИВТ-002', 'ИСП-221', 1),
    ('Сидоров', 'Алексей', 'Петрович', '2003-11-08', 'М', '+79003334455', 'sidorov@mail.ru', 'ИВТ-003', 'ИСП-222', 1);

-- Вставка тестовых данных: курсы (3 записи для init.sql, остальные в CSV)
INSERT INTO courses (name, hours, teacher_id, program_id) VALUES
    ('Основы программирования', 72, 1, 1),
    ('Базы данных', 108, 2, 1),
    ('Веб-разработка', 144, 3, 1);

-- Вставка тестовых данных: обучение (3 записи для init.sql, остальные в CSV)
INSERT INTO enrollments (student_id, program_id, start_date, end_date, status) VALUES
    (1, 1, '2023-09-01', NULL, 'обучается'),
    (2, 1, '2023-09-01', NULL, 'обучается'),
    (3, 1, '2023-09-01', NULL, 'обучается');

-- Вставка тестовых данных: преподавание (3 записи для init.sql, остальные в CSV)
INSERT INTO teaching_assignments (teacher_id, course_id, start_date, end_date, status) VALUES
    (1, 1, '2023-09-01', NULL, 'ведёт'),
    (2, 2, '2023-09-01', NULL, 'ведёт'),
    (3, 3, '2023-09-01', NULL, 'ведёт');

-- Вставка ролей
INSERT INTO roles (name, description) VALUES
    ('admin', 'Суперадминистратор системы'),
    ('center_admin', 'Администратор учебного центра'),
    ('user', 'Пользователь системы (студент/преподаватель)'),
    ('guest', 'Гостевой доступ (только просмотр)');

-- Вставка тестовых данных: пользователи системы ( пароли SHA-256 )
INSERT INTO users (login, password, role_id) VALUES
    ('admin', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918', 1),
    ('center_admin', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', 2),
    ('user', '04f8996da763b7a969b1028ee3007569eaf3a635486ddab211d512c85b9df8fb', 3),
    ('guest', '84983c60f7daadc1cb8698621f802c0d9f9a3c3c295c810748fb048115c186ec', 4);