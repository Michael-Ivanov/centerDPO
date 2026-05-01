-- Создание таблиц БД centerDPO

-- Таблица пользователей системы
DROP TABLE IF EXISTS users CASCADE;
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    login VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(64) NOT NULL,
    role VARCHAR(20) NOT NULL CHECK (role IN ('admin', 'center_admin', 'user', 'guest'))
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

-- Права для роли admin (полный доступ)
GRANT ALL PRIVILEGES ON students TO admin;
GRANT ALL PRIVILEGES ON teachers TO admin;
GRANT ALL PRIVILEGES ON programs TO admin;
GRANT ALL PRIVILEGES ON courses TO admin;
GRANT ALL PRIVILEGES ON users TO admin;
GRANT ALL PRIVILEGES ON ALL SEQUENCES TO admin;
GRANT CREATE ON DATABASE centerDPO TO admin;

-- Вставка тестовых данных: программы
INSERT INTO programs (code, name, description, duration_months) VALUES
    ('09.02.07', 'Информационные системы и программирование', 'Подготовка специалистов по разработке ИС', 36),
    ('09.02.01', 'Компьютерные системы и комплексы', 'Подготовка специалистов по обслуживанию КС', 34),
    ('09.02.06', 'Сетевое и системное администрирование', 'Подготовка администраторов сетей', 36);

-- Вставка тестовых данных: преподаватели
INSERT INTO teachers (last_name, first_name, middle_name, birth_date, gender, phone, email, teacher_id, position) VALUES
    ('Яицкая', 'Елена', 'Владимировна', '1985-03-10', 'Ж', '+79006667788', 'yaitskaya@edu.ru', 'ПР-001', 'Преподаватель'),
    ('Кузнецов', 'Олег', 'Игоревич', '1980-06-25', 'М', '+79007778899', 'kuznetsov@edu.ru', 'ПР-002', 'Старший преподаватель'),
    ('Волкова', 'Татьяна', 'Николаевна', '1975-12-01', 'Ж', '+79008889900', 'volkova@edu.ru', 'ПР-003', 'Доцент'),
    ('Морозов', 'Сергей', 'Викторович', '1990-04-18', 'М', '+79009990011', 'morozov@edu.ru', 'ПР-004', 'Преподаватель'),
    ('Новикова', 'Екатерина', 'Андреевна', '1988-08-22', 'Ж', '+79000001122', 'novikova@edu.ru', 'ПР-005', 'Старший преподаватель');

-- Вставка тестовых данных: студенты
INSERT INTO students (last_name, first_name, middle_name, birth_date, gender, phone, email, student_id, "group", program_id) VALUES
    ('Иванов', 'Иван', 'Иванович', '2003-05-15', 'М', '+79001112233', 'ivanov@mail.ru', 'ИВТ-001', 'ИСП-221', 1),
    ('Петрова', 'Мария', 'Сергеевна', '2004-02-20', 'Ж', '+79002223344', 'petrova@mail.ru', 'ИВТ-002', 'ИСП-221', 1),
    ('Сидоров', 'Алексей', 'Петрович', '2003-11-08', 'М', '+79003334455', 'sidorov@mail.ru', 'ИВТ-003', 'ИСП-222', 1),
    ('Козлова', 'Анна', 'Дмитриевна', '2004-07-03', 'Ж', '+79004445566', 'kozlova@mail.ru', 'ИВТ-004', 'ИСП-222', 1),
    ('Смирнов', 'Дмитрий', 'Алексеевич', '2003-09-12', 'М', '+79005556677', 'smirnov@mail.ru', 'ИВТ-005', 'ИСП-221', 1);

-- Вставка тестовых данных: курсы
INSERT INTO courses (name, hours, teacher_id, program_id) VALUES
    ('Основы программирования', 72, 1, 1),
    ('Базы данных', 108, 2, 1),
    ('Веб-разработка', 144, 3, 1),
    ('Компьютерные сети', 108, 4, 3),
    ('Системное администрирование', 144, 5, 3);

-- Вставка тестовых данных: пользователи системы ( пароли SHA-256 )
INSERT INTO users (login, password, role) VALUES
    ('admin', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918', 'admin'),
    ('center_admin', '04f8996da763b7a969b1028ee3007569eaf3a635486ddab211d512c85b9df8fb', 'center_admin'),
    ('user', 'a665a45920422f09d92121159094825a3f3a9ba8e2aabb4e1e28e84a3c0fde5c', 'user'),
    ('guest', 'e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855', 'guest');