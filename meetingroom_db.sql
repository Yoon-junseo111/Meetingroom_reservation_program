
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

SELECT * FROM rooms;

-- reservations 테이블에 예약 데이터 삽입
INSERT INTO reservations
-- 저장할 컬럼 지정
(user_name, room_id, reservation_date, start_time, end_time)

-- 예약 데이터 입력
VALUES
-- 김철수: 회의실 1번, 2026년 11월 24일, 09시 ~ 10시
('김철수', 1, '2026-11-24', '09:00:00', '10:00:00'),

-- 이영희: 회의실 1번, 2026년 11월 24일, 10시 ~ 11시
('이영희', 1, '2026-11-24', '10:00:00', '11:00:00'),

-- 홍길동: 회의실 2번, 2026년 11월 24일, 13시 ~ 14시
('홍길동', 2, '2026-11-24', '13:00:00', '14:00:00');

SELECT * FROM reservations;