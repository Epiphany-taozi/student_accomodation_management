-- 建库（如果已存在可以不执行）
CREATE DATABASE IF NOT EXISTS dormitory_db
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE dormitory_db;

-- =========================
-- 1. 宿舍表
-- =========================
CREATE TABLE dorm (
    id INT PRIMARY KEY AUTO_INCREMENT,
    building VARCHAR(50) NOT NULL,
    room_no VARCHAR(20) NOT NULL
);

-- =========================
-- 2. 综合评分表（整体情况）
-- =========================
CREATE TABLE dorm_score (
    id INT PRIMARY KEY AUTO_INCREMENT,
    dorm_id INT NOT NULL,
    score INT NOT NULL,
    score_date DATE NOT NULL,
    CONSTRAINT fk_dorm_score_dorm
        FOREIGN KEY (dorm_id) REFERENCES dorm(id)
        ON DELETE CASCADE
);

-- =========================
-- 3. 卫生检查表
-- =========================
CREATE TABLE hygiene_check (
    id INT PRIMARY KEY AUTO_INCREMENT,
    dorm_id INT NOT NULL,
    score INT NOT NULL,
    check_date DATE NOT NULL,
    CONSTRAINT fk_hygiene_dorm
        FOREIGN KEY (dorm_id) REFERENCES dorm(id)
        ON DELETE CASCADE
);

-- =========================
-- 4. 示例数据（用于演示）
-- =========================
INSERT INTO dorm (building, room_no) VALUES
('1号楼', '101'),
('1号楼', '102'),
('2号楼', '201'),
('2号楼', '202');

INSERT INTO dorm_score (dorm_id, score, score_date) VALUES
(1, 85, '2025-05-01'),
(1, 90, '2025-05-08'),
(2, 80, '2025-05-01'),
(3, 88, '2025-05-01'),
(4, 92, '2025-05-01');

INSERT INTO hygiene_check (dorm_id, score, check_date) VALUES
(1, 90, '2025-05-02'),
(2, 85, '2025-05-02'),
(3, 88, '2025-05-02'),
(4, 95, '2025-05-02');
    