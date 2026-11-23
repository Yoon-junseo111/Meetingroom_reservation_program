
-- 회의실 예약 데이터베이스 선택
USE meetingroom_db;

-- 회의실 정보 테이블 생성
CREATE TABLE rooms (
    room_id INT PRIMARY KEY,
    room_name VARCHAR(50) NOT NULL,
    capacity INT NOT NULL
);

-- 예약 정보 테이블 생성
CREATE TABLE reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    user_name VARCHAR(50) NOT NULL,
    room_id INT NOT NULL,
    reservation_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    FOREIGN KEY (room_id) REFERENCES rooms(room_id)
);


INSERT INTO rooms (room_id, room_name, capacity)
VALUES
(1, '회의실 1', 6),
(2, '회의실 2', 8),
(3, '회의실 3', 12);