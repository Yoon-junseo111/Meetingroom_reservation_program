# Meeting Room Reservation System

Java를 이용한 회의실 예약 관리 시스템입니다.

사용자가 회의실을 조회하고 예약할 수 있도록 구성했으며,
Java를 활용하여 메뉴 기반의 기본적인 예약 관리 기능을 구현했습니다.

---

## 프로젝트 개요

### 프로젝트명

**Meeting Room Reservation System**

### 프로젝트 목적

회의실을 효율적으로 관리하고 사용자가 원하는 회의실을
간편하게 조회하고 예약할 수 있는 시스템을 구현하는 것을 목표로 합니다.

이번 프로젝트에서는 Java를 활용하여 프로그램의 기본적인 구조를 설계하고,
회의실 조회 및 예약 기능을 단계적으로 구현합니다.

추후 MySQL과 JDBC를 연동하여 회의실 및 예약 데이터를
실제 데이터베이스에 저장하고 관리할 수 있도록 확장할 예정입니다.

---

## 개발 환경

- **Language:** Java
- **Database:** MySQL
- **IDE:** Visual Studio Code
- **Database Connectivity:** JDBC
- **Version Control:** Git / GitHub

---

# Day 1 - 회의실 예약 관리 시스템 기본 기능 구현

## 1. 기본 메뉴 시스템 구현

먼저 회의실 예약 관리 시스템의 기본적인 메뉴를 구성했습니다.

프로그램 실행 시 다음과 같은 메뉴가 출력되도록 구현했습니다.

- 회의실 조회
- 예약 등록
- 예약 조회
- 예약 취소
- 프로그램 종료

사용자가 메뉴 번호를 입력하면 선택한 메뉴에 맞는
기능이 실행되도록 기본적인 메뉴 구조를 구현했습니다.

### 메뉴 출력

![Day 1](result/day1.png)

### 메뉴 1번 선택

회의실 조회 메뉴를 선택했을 때 해당 메뉴가 정상적으로
선택되는지 확인했습니다.

![Day 1-1](result/day1-1.png)

### 메뉴 2번 선택

예약 등록 메뉴를 선택했을 때 해당 메뉴가 정상적으로
선택되는지 확인했습니다.

![Day 1-2](result/day1-2.png)

### 메뉴 5번 선택

프로그램 종료 메뉴를 선택했을 때 프로그램이 정상적으로
종료되는지 확인했습니다.

![Day 1-3](result/day1-3.png)

---

## 2. 회의실 목록 조회 기능 구현

기본 메뉴에서 `1. 회의실 조회`를 선택했을 때 등록된 회의실 목록이 화면에 출력되도록 구현했습니다.

회의실 번호와 회의실 이름, 수용 인원을 확인할 수 있도록 구성했으며, 등록된 회의실 정보가 정상적으로 출력되는 것을 확인했습니다.

![Day 1 회의실 조회](result/day1-4.png)

위 화면을 통해 회의실 조회 기능이 정상적으로 동작하는 것을 확인했습니다.


## 3. 예약 등록 기능 구현

기본 메뉴에서 `2. 예약 등록`을 선택했을 때 예약자 이름, 회의실 번호, 예약 날짜를 입력할 수 있도록 구현했습니다.
사용자가 입력한 예약 정보를 화면에 출력하여 예약 등록 과정이 정상적으로 처리되는 것을 확인했습니다.

![Day 1 예약 등록](result/day1-5.png)

위 화면을 통해 예약자 정보와 회의실 번호, 예약 날짜가 정상적으로 입력되고 출력되는 것을 확인했습니다.
## 구현 기능

- Java 기본 메뉴 시스템 구현
- 사용자 메뉴 선택 기능 구현
- 프로그램 종료 기능 구현
- `Room` 클래스를 이용한 회의실 데이터 구성
- 회의실 목록 조회 기능 구현
- 예약자 이름 입력 기능 구현
- 회의실 번호 입력 기능 구현
- 예약 날짜 입력 기능 구현
- 예약 정보 출력 기능 구현

# Day 2 - 예약 관리 기능 구현

## 1. Reservation 클래스 구현

예약 정보를 하나의 객체로 관리하기 위해 `Reservation` 클래스를 구현했습니다.

예약 번호, 예약자 이름, 회의실 번호, 예약 날짜를 하나의 예약 정보로 관리할 수 있도록 구성했습니다.

또한 예약 정보를 화면에 출력할 수 있도록 기능을 구성하여 예약 조회 및 관리에 활용할 수 있도록 구현했습니다.

![Day 2 Reservation 클래스 구현](result/day2.png)

위 화면을 통해 Java 프로그램이 정상적으로 컴파일 및 실행되는 것을 확인했습니다.

## 2. 예약 등록 기능 구현

예약 등록 메뉴를 선택했을 때 예약자 이름, 회의실 번호, 예약 날짜를 입력받도록 구현했습니다.

입력받은 정보를 이용하여 `Reservation` 객체를 생성하고 예약 배열에 저장하도록 구성했습니다.

또한 현재 등록된 예약 개수를 관리하여 새로운 예약이 다음 배열 위치에 저장되도록 구현했습니다.

![Day 2 예약 등록](result/day2_1.png)

위 화면을 통해 예약자 이름, 회의실 번호, 예약 날짜를 입력하여 예약을 등록할 수 있는 것을 확인했습니다.

## 3. 여러 예약 등록 및 예약 목록 조회

예약 등록 기능을 이용하여 여러 개의 예약 정보를 등록하고, 등록된 예약을 한 번에 조회할 수 있도록 구현했습니다.

김철수와 이영희의 예약 정보를 각각 등록하여 여러 예약 정보를 관리할 수 있는 것을 확인했습니다.

![Day 2 여러 예약 등록](result/day2_2.png)

위 화면을 통해 두 개의 예약 정보가 정상적으로 등록되는 것을 확인했습니다.

등록된 예약 정보를 조회했을 때 예약 번호, 예약자 이름, 회의실 번호, 예약 날짜가 함께 출력되도록 구현했습니다.

![Day 2 예약 목록 조회](result/day2_3.png)

위 화면을 통해 등록된 여러 예약 정보가 정상적으로 조회되는 것을 확인했습니다.

## 4. 예약 취소 기능 구현

등록된 예약을 예약 번호를 기준으로 취소할 수 있도록 예약 취소 기능을 구현했습니다.

사용자가 취소할 예약 번호를 입력하면 해당 예약을 검색하고, 예약 배열에서 해당 정보를 제거하도록 구성했습니다.

예약이 취소된 이후에는 남아 있는 예약 정보가 정상적으로 유지되도록 구현했습니다.

![Day 2 예약 취소 전 예약 등록](result/day2_4.png)

위 화면을 통해 김철수와 이영희의 예약이 정상적으로 등록된 상태를 확인했습니다.

김철수의 예약 번호를 입력하여 예약을 취소한 후 다시 예약 목록을 조회하여 취소된 예약이 목록에서 제거되는지 확인했습니다.

![Day 2 예약 취소 결과](result/day2_5.png)

위 화면을 통해 김철수의 예약이 정상적으로 취소되고, 예약 조회 결과에 이영희의 예약만 남아 있는 것을 확인했습니다.

---


# Day 3 - 예약 검증 기능 구현

## 1. 예약 날짜 유효성 검사

예약 등록 시 날짜 형식을 검증하는 기능을 구현했습니다.

- YYYY-MM-DD 형식으로 날짜 입력
- 잘못된 형식이나 존재하지 않는 날짜 입력 방지
- 잘못된 날짜 입력 시 안내 메시지 출력 후 재입력 요청

**실행 결과**

![예약 날짜 유효성 검사](result/day3.png)

## 2. 회의실 번호 유효성 검사

등록된 회의실 번호인지 확인하는 기능을 구현했습니다.

- 등록된 회의실 번호 확인
- 존재하지 않는 번호 입력 시 오류 메시지 출력
- 올바른 회의실 번호를 입력할 때까지 재입력 요청

**실행 결과**

![회의실 번호 유효성 검사](result/day3_1.png)

## 3. 중복 예약 방지

같은 회의실에 동일한 날짜로 중복 예약할 수 없도록 구현했습니다.

- 기존 예약 정보와 회의실 번호 및 예약 날짜 비교
- 동일한 회의실과 날짜로 예약 시 중복 예약 방지
- 다른 회의실 또는 다른 날짜는 예약 가능

## 4. 최대 예약 개수 제한

예약 배열의 최대 수용 개수를 6개로 제한했습니다.

- 최대 예약 가능 개수 6개로 설정
- 예약 개수가 최대치에 도달하면 추가 예약 차단
- 최대 예약 개수 초과 시 안내 메시지 출력

**실행 결과**

![최대 예약 개수 제한](result/day3_3.png)

※ 최대 예약 개수 초과 여부를 확인하기 위한 결과 화면입니다. 예약 등록 과정은 생략하고, 예약 가능 개수를 초과했을 때 출력되는 안내 메시지를 확인했습니다.

## 구현 기능

- 회의실 정보 조회
- 예약 등록
- 예약 정보 조회
- 예약 취소
- 예약 날짜 유효성 검사
- 회의실 번호 유효성 검사
- 중복 예약 방지
- 최대 예약 개수 제한


## Day 4 - 예약 시간 관리 및 예약 취소 확인 기능 구현

### 1. 예약 시작 시간 및 종료 시간 관리

예약 등록 시 시작 시간과 종료 시간을 입력하도록 개선했습니다.

- `HH:mm` 형식으로 시간 입력
- 잘못된 시간 형식 입력 시 재입력 요청
- 종료 시간이 시작 시간보다 늦도록 검증

![예약 시간 입력 및 등록 결과](result/day4.png)

### 2. 예약 시간 중복 방지

동일한 회의실과 날짜에 이미 등록된 예약과 시간이 겹치는 경우 예약을 등록하지 않도록 구현했습니다.

- 동일 회의실 및 날짜의 기존 예약 시간 확인
- 예약 시간이 겹치면 등록 거부
- 기존 예약 종료 시간과 새 예약 시작 시간이 같으면 예약 허용

![연속된 시간대 예약 결과](result/day4_1.png)

![예약 시간 중복 방지 결과](result/day4_2.png)

### 3. 예약 취소 전 확인 기능

예약을 취소하기 전에 해당 예약의 상세 정보를 표시하고, 사용자가 취소 여부를 선택하도록 개선했습니다.

- 취소할 예약 번호 입력
- 예약자, 회의실, 날짜 및 예약 시간 확인
- `Y` 입력 시 예약 취소
- `N` 입력 시 예약 유지
- 잘못된 입력 시 예약을 취소하지 않도록 처리

![김철수 예약 등록 결과](result/day4_3.png)

![예약 취소 거부 입력](result/day4_4.png)

### 4. 예약 취소 결과 확인

취소 여부에 따른 예약 목록의 변화를 조회하여 기능이 정상적으로 작동하는지 확인했습니다.

- 취소 거부 후 기존 예약 유지 확인
- 취소 승인 후 해당 예약 삭제 확인

![취소 거부 후 예약 유지 확인](result/day4_5.png)

![예약 취소 승인 입력](result/day4_6.png)

![취소 완료 후 예약 목록 확인](result/day4_7.png)

## 구현 기능

- 예약 시작 시간 및 종료 시간 입력
- 시간 형식 유효성 검사
- 종료 시간이 시작 시간보다 늦도록 검증
- 동일 회의실 및 날짜의 예약 시간 중복 방지
- 연속된 시간대의 예약 허용
- 예약 취소 전 상세 정보 확인
- 사용자 확인(`Y/N`)을 통한 예약 취소 처리
- 취소 거부 및 취소 완료 후 예약 목록 조회를 통한 결과 확인


## Day 6 - MySQL 데이터베이스 구축 및 데이터 저장

### 1. MySQL 데이터베이스 연결 설정
MySQL Workbench를 설치하고 회의실 예약 관리 시스템에서 사용할 데이터베이스 연결을 설정하였다.

- Connection Name: MeetingroomDB
- Connection Method: MySQL
- Host: localhost
- Port: 3306
- User: root

![MySQL 연결 설정](result/day6.png)

### 2. 데이터베이스 생성 및 연결 확인
MySQL Workbench를 통해 MySQL 서버에 정상적으로 연결하고 회의실 예약 관리 시스템에서 사용할 `meetingroom_db` 데이터베이스를 생성하였다.

데이터베이스 생성 후 해당 데이터베이스를 선택하여 이후 테이블 생성 및 데이터 입력 작업을 진행하였다.

![데이터베이스 생성 및 연결 확인](result/day6_1.png)

### 3. 회의실 및 예약 정보 테이블 생성
회의실 정보와 예약 정보를 각각 관리하기 위해 `rooms` 테이블과 `reservations` 테이블을 생성하였다.

- `rooms`: 회의실 번호, 회의실 이름, 수용 인원 관리
- `reservations`: 예약 번호, 예약자 이름, 회의실 번호, 예약 날짜, 시작 시간, 종료 시간 관리

예약 테이블의 `reservation_id`는 AUTO_INCREMENT를 사용하여 예약 데이터가 추가될 때마다 자동으로 번호가 증가하도록 설정하였다.

또한 `reservations` 테이블의 `room_id`를 `rooms` 테이블의 `room_id`와 연결하여 Foreign Key를 설정하였다.

![테이블 생성 SQL](result/day6_2.png)

### 4. 회의실 데이터 등록 및 조회
SQL INSERT 문을 사용하여 총 3개의 회의실 정보를 데이터베이스에 등록하였다.

| 회의실 번호 | 회의실 이름 | 수용 인원 |
|---|---|---|
| 1 | 회의실 1 | 6명 |
| 2 | 회의실 2 | 8명 |
| 3 | 회의실 3 | 12명 |

등록된 회의실 데이터는 SELECT 문을 사용하여 정상적으로 저장되었는지 확인하였다.

![회의실 데이터 등록 및 조회](result/day6_3.png)

### 5. 예약 데이터 등록 및 조회
회의실 예약 데이터를 `reservations` 테이블에 등록하였다.

| 예약자 | 회의실 | 예약 날짜 | 시작 시간 | 종료 시간 |
|---|---|---|---|---|
| 김철수 | 회의실 1 | 2026-11-24 | 09:00 | 10:00 |
| 이영희 | 회의실 1 | 2026-11-24 | 10:00 | 11:00 |
| 홍길동 | 회의실 2 | 2026-11-24 | 13:00 | 14:00 |

예약 데이터를 등록한 후 SELECT 문을 실행하여 데이터베이스에 정상적으로 저장된 것을 확인하였다.

![예약 데이터 등록 및 조회](result/day6_4.png)

### 6. SQL 코드

```sql
-- 회의실 예약 관리 시스템 데이터베이스 생성
CREATE DATABASE meetingroom_db;

-- 사용할 데이터베이스 선택
USE meetingroom_db;


-- 회의실 정보 테이블 생성
CREATE TABLE rooms (
    -- 회의실 고유 번호를 기본 키로 설정
    room_id INT PRIMARY KEY,

    -- 회의실 이름 저장
    room_name VARCHAR(50) NOT NULL,

    -- 회의실 최대 수용 인원 저장
    capacity INT NOT NULL
);


-- 예약 정보 테이블 생성
CREATE TABLE reservations (
    -- 예약 번호를 기본 키로 설정하고 자동 증가
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,

    -- 예약자 이름 저장
    user_name VARCHAR(50) NOT NULL,

    -- 예약한 회의실 번호 저장
    room_id INT NOT NULL,

    -- 예약 날짜 저장
    reservation_date DATE NOT NULL,

    -- 예약 시작 시간 저장
    start_time TIME NOT NULL,

    -- 예약 종료 시간 저장
    end_time TIME NOT NULL,

    -- 회의실 번호를 외래 키로 설정
    -- rooms 테이블의 room_id와 연결
    FOREIGN KEY (room_id) REFERENCES rooms(room_id)
);


-- 회의실 데이터 등록
INSERT INTO rooms (room_id, room_name, capacity)
VALUES
(1, '회의실 1', 6),
(2, '회의실 2', 8),
(3, '회의실 3', 12);


-- 등록된 회의실 데이터 조회
SELECT * FROM rooms;


-- 예약 데이터 등록
INSERT INTO reservations
(user_name, room_id, reservation_date, start_time, end_time)
VALUES
('김철수', 1, '2026-11-24', '09:00:00', '10:00:00'),
('이영희', 1, '2026-11-24', '10:00:00', '11:00:00'),
('홍길동', 2, '2026-11-24', '13:00:00', '14:00:00');


-- 등록된 예약 데이터 조회
SELECT * FROM reservations;
```

### 7. 구현 결과
- MySQL 데이터베이스 연결 설정 완료
- `meetingroom_db` 데이터베이스 생성 완료
- `rooms`, `reservations` 테이블 생성 완료
- Primary Key 및 Auto Increment 설정
- Foreign Key를 통한 테이블 간 관계 설정
- 회의실 데이터 3개 등록 및 조회 완료
- 예약 데이터 3개 등록 및 조회 완료
- SQL을 이용한 데이터 저장 및 조회 확인



## Day 7. Java와 MySQL JDBC 연동 환경 구축

이번 단계에서는 Java 프로그램과 MySQL 데이터베이스를 연결하기 위한 JDBC 개발 환경을 구축하였다.

MySQL Connector/J를 다운로드하고 Java 프로젝트에 추가하여 데이터베이스 연결에 필요한 라이브러리를 설정하였다.

### 1. MySQL Connector/J 다운로드

Java와 MySQL을 연결하기 위해 MySQL 공식 홈페이지에서 MySQL Connector/J를 다운로드하였다.

Windows 환경에서 사용할 수 있도록 Platform Independent ZIP Archive 파일을 선택하였다.

![Day 7](result/day7.png)

### 2. JDBC 라이브러리 프로젝트에 추가

다운로드한 MySQL Connector/J의 압축을 해제한 후, 내부에 있는 JAR 파일을 Java 프로젝트의 `lib` 폴더에 추가하였다.

이를 통해 Java 프로젝트에서 MySQL JDBC 드라이버를 사용할 수 있도록 준비하였다.

![Day 7-1](result/day7_1.png)

### 3. VS Code JDBC 라이브러리 설정

VS Code에서 JDBC 라이브러리를 인식할 수 있도록 `.vscode` 폴더 안에 `settings.json` 파일을 생성하였다.

다음 설정을 추가하여 `lib` 폴더 내부의 JAR 파일을 Java 프로젝트의 참조 라이브러리로 등록하였다.

```json
{
    "java.project.referencedLibraries": [
        "lib/**/*.jar"
    ]
}
```

![Day 7-2](result/day7_2.png)

### 4. Java와 MySQL 데이터베이스 연결 성공

`DBConnectionTest.java` 파일을 생성하고 JDBC를 활용하여 MySQL 데이터베이스에 접속하는 테스트를 진행하였다.

기존에 생성한 `meetingroom_db` 데이터베이스에 접속 정보를 설정하고, Java에서 데이터베이스 연결을 시도하였다.

최종적으로 MySQL 데이터베이스 연결에 성공하여 Java 프로그램과 MySQL 데이터베이스 간의 연동 환경을 구축하였다.

![Day 7-3](result/day7_3.png)

### 구현 결과

- MySQL Connector/J 다운로드
- JDBC 드라이버 프로젝트에 추가
- VS Code 참조 라이브러리 설정
- Java와 MySQL 연결 테스트
- JDBC 기반 데이터베이스 연동 환경 구축 완료

## Day 8. Java와 MySQL 데이터베이스 연동 및 예약자 검색 기능 구현

이번 단계에서는 Java 프로그램과 MySQL 데이터베이스를 JDBC를 이용하여 연동하고, 데이터베이스에 저장된 회의실 예약 정보를 Java에서 조회할 수 있도록 구현하였다.

또한 데이터베이스 비밀번호를 환경변수로 관리하도록 수정하여 보안을 강화하였으며, 전체 예약 정보 조회 기능과 예약자 이름으로 검색하는 기능을 추가하였다.

작업 과정에서 발생한 한글 검색 오류도 해결하여 Java 프로그램에서 한글 이름으로 예약 정보를 정상적으로 검색할 수 있도록 구현하였다.

### 1. MySQL Connector/J 라이브러리 및 환경변수 설정

Java에서 MySQL 데이터베이스에 접속하기 위해 MySQL Connector/J 라이브러리를 프로젝트에 추가하였다.

또한 데이터베이스 비밀번호가 Java 코드에 직접 노출되지 않도록 환경변수를 사용하도록 수정하였다.

기존에는 비밀번호를 코드에 직접 작성할 수 있었지만, GitHub에 소스 코드를 업로드할 경우 비밀번호가 노출될 위험이 있기 때문에 환경변수에서 비밀번호를 가져오도록 변경하였다.

```java
String url = "jdbc:mysql://localhost:3306/meetingroom_db?serverTimezone=Asia/Seoul";
String user = "root";

// 비밀번호는 환경변수에서 가져오기
String password = System.getenv("MYSQL_PASSWORD");

if (password == null || password.isEmpty()) {
    System.out.println("MySQL 비밀번호가 설정되지 않았습니다.");
    return;
}
```

`System.getenv("MYSQL_PASSWORD")`를 사용하면 운영체제에 설정된 환경변수 값을 가져올 수 있다.

이를 통해 실제 비밀번호를 Java 소스 코드에 직접 작성하지 않고 데이터베이스에 접속할 수 있도록 수정하였다.

![Day 8](result/day8.png)

### 2. Java와 MySQL 데이터베이스 연결 확인

환경변수 설정을 완료한 후 Java에서 MySQL 데이터베이스에 정상적으로 접속되는지 확인하였다.

데이터베이스 연결에는 `DriverManager.getConnection()` 메서드를 사용하였다.

```java
Connection conn = DriverManager.getConnection(url, user, password);

System.out.println("MySQL 데이터베이스 연결 성공!");
```

`DriverManager.getConnection()`은 데이터베이스 접속 정보를 이용하여 연결 객체인 Connection을 생성한다.

최종적으로 Java 프로그램에서 MySQL 데이터베이스에 정상적으로 접속되는 것을 확인하였다.

![Day 8-1](result/day8_1.png)

### 3. reservations 테이블 구조 확인

Java에서 예약 정보를 조회하기 전에 MySQL Workbench에서 `reservations` 테이블의 구조를 확인하였다.

다음 SQL 명령어를 실행하였다.

```sql
USE meetingroom_db;

DESCRIBE reservations;
```

`DESCRIBE` 명령어를 사용하면 테이블의 컬럼 이름과 데이터 타입, 기본 키 등의 구조를 확인할 수 있다.

확인한 테이블의 주요 컬럼은 다음과 같다.

| 컬럼명 | 데이터 타입 | 설명 |
|---|---|---|
| reservation_id | INT | 예약 고유 번호 |
| user_name | VARCHAR(50) | 예약자 이름 |
| room_id | INT | 회의실 번호 |
| reservation_date | DATE | 예약 날짜 |
| start_time | TIME | 예약 시작 시간 |
| end_time | TIME | 예약 종료 시간 |

이를 통해 Java에서 조회할 예약 데이터의 구조를 확인하였다.

![Day 8-2](result/day8_2.png)

### 4. Java에서 전체 예약 정보 조회

MySQL 데이터베이스 연결에 성공한 후 Java에서 `reservations` 테이블의 전체 예약 정보를 조회하도록 구현하였다.

다음 SQL 명령어를 사용하였다.

```sql
SELECT *
FROM reservations
ORDER BY reservation_date, start_time;
```

- `SELECT *` : 테이블에 저장된 모든 컬럼을 조회한다.
- `FROM reservations` : reservations 테이블에서 데이터를 가져온다.
- `ORDER BY` : 조회 결과를 특정 기준으로 정렬한다.
- `reservation_date, start_time` : 예약 날짜와 시작 시간을 기준으로 정렬한다.

Java에서는 `Statement` 객체로 SQL을 실행하고 `ResultSet` 객체를 이용하여 조회 결과를 가져왔다.

```java
Statement stmt = conn.createStatement();

String sql = "SELECT * FROM reservations ORDER BY reservation_date, start_time";

ResultSet rs = stmt.executeQuery(sql);
```

`while(rs.next())` 반복문을 사용하여 조회된 예약 정보를 한 행씩 가져오도록 구현하였다.

- `rs.next()` : 조회 결과에서 다음 행으로 이동한다.
- `getInt()` : 정수형 데이터를 가져온다.
- `getString()` : 문자열 데이터를 가져온다.
- `getDate()` : 날짜 데이터를 가져온다.
- `getTime()` : 시간 데이터를 가져온다.

![Day 8-3](result/day8_3.png)

### 5. 예약 정보 출력 형식 개선

기존에는 데이터베이스에서 가져온 예약 정보가 단순하게 출력되어 여러 예약 내역을 한눈에 확인하기 어려웠다.

이를 개선하기 위해 예약 번호, 예약자, 회의실 번호, 예약 날짜, 예약 시간을 각각 구분하여 출력하도록 수정하였다.

```java
System.out.println("\n================================");
System.out.println("          회의실 예약 목록");
System.out.println("================================");

System.out.println("\n--------------------------------");
System.out.println("예약 번호: " + reservationId);
System.out.println("예약자: " + userName);
System.out.println("회의실: " + roomId + "번");
System.out.println("예약 날짜: " + reservationDate);
System.out.println("예약 시간: " + startTime + " ~ " + endTime);
System.out.println("--------------------------------");
```

또한 `hasReservation` 변수를 사용하여 조회된 예약 정보가 존재하는지 확인하고, 예약 정보가 없는 경우 별도의 안내 메시지가 출력되도록 구현하였다.

이를 통해 여러 예약 내역을 보다 쉽게 확인할 수 있도록 가독성을 개선하였다.

![Day 8-4](result/day8_4.png)
![Day 8-5](result/day8_5.png)

### 6. MySQL Workbench에서 예약 데이터 확인

Java에서 예약자 이름 검색 기능을 구현하기 전에 MySQL Workbench에서 실제 예약 데이터가 정상적으로 저장되어 있는지 확인하였다.

다음 SQL 명령어를 실행하였다.

```sql
USE meetingroom_db;

SELECT reservation_id, user_name, room_id
FROM reservations;
```

조회 결과 총 6개의 예약 데이터가 저장되어 있는 것을 확인하였다.

- 김철수: 2건
- 이영희: 2건
- 홍길동: 2건

이를 통해 Java에서 검색할 예약 정보가 MySQL 데이터베이스에 정상적으로 저장되어 있음을 확인하였다.

![Day 8-6](result/day8_6.png)

### 7. 예약자 이름으로 예약 정보 검색 기능 구현

전체 예약 정보를 조회하는 기능에 이어, 사용자가 입력한 예약자 이름을 기준으로 해당 사용자의 예약 내역만 조회하는 기능을 추가하였다.

먼저 Java의 `Scanner`를 사용하여 검색할 예약자 이름을 입력받도록 구현하였다.

```java
Scanner scanner = new Scanner(System.in, "UTF-8");

System.out.println("================================");
System.out.println("          예약자 검색");
System.out.println("================================");

System.out.print("검색할 예약자 이름을 입력하세요: ");

String searchName = scanner.nextLine().trim();
```

- `Scanner` : 사용자로부터 키보드 입력을 받는다.
- `nextLine()` : 한 줄 전체를 문자열로 입력받는다.
- `trim()` : 입력한 문자열 앞뒤의 불필요한 공백을 제거한다.

검색할 이름이 입력되지 않은 경우에는 검색을 진행하지 않도록 예외 처리를 추가하였다.

이후 SQL의 `WHERE` 조건을 이용하여 입력한 이름과 일치하는 예약 정보만 조회하도록 구현하였다.

```java
String sql = "SELECT * FROM reservations "
           + "WHERE user_name = ? "
           + "ORDER BY reservation_date, start_time";
```

검색어는 `PreparedStatement`를 이용하여 설정하였다.

```java
PreparedStatement pstmt = conn.prepareStatement(sql);

pstmt.setString(1, searchName);

ResultSet rs = pstmt.executeQuery();
```

`PreparedStatement`는 SQL 문장을 미리 준비한 다음 검색할 값을 설정하여 실행하는 방식이다.

- `conn.prepareStatement(sql)` : SQL 문장을 준비한다.
- `pstmt.setString(1, searchName)` : 첫 번째 물음표에 검색할 이름을 설정한다.
- `pstmt.executeQuery()` : SQL을 실행하고 검색 결과를 가져온다.

이를 통해 사용자가 입력한 예약자 이름과 일치하는 예약 내역만 조회할 수 있도록 구현하였다.

### 8. 한글 검색 오류 발생 및 해결

예약자 이름 검색 기능을 구현한 후 `이영희`를 입력하여 테스트하였다.

하지만 MySQL Workbench에는 해당 예약자의 정보가 정상적으로 저장되어 있음에도 Java 프로그램에서는 검색 결과가 없다는 메시지가 출력되었다.

먼저 MySQL Workbench에서 SQL 명령어를 실행하여 실제 예약 데이터가 정상적으로 존재하는지 확인하였다.

```sql
SELECT reservation_id, user_name, room_id
FROM reservations;
```

데이터베이스에는 문제가 없음을 확인한 후 Java 프로그램의 한글 입력 및 문자 인코딩 설정을 확인하였다.

**첫 번째 해결 시도: Scanner 인코딩 설정**

기존 코드에서 Scanner가 기본 입력 인코딩을 사용하고 있었기 때문에 UTF-8을 명시하도록 수정하였다.

```java
Scanner scanner = new Scanner(System.in, "UTF-8");
```

**두 번째 해결 시도: JDBC 연결 문자 인코딩 설정**

MySQL과 통신할 때 UTF-8 문자 인코딩을 사용하도록 JDBC 연결 주소를 수정하였다.

```java
String url = "jdbc:mysql://localhost:3306/meetingroom_db?serverTimezone=Asia/Seoul&characterEncoding=UTF-8";
```

하지만 위 두 가지 방법을 적용한 후에도 검색 문제가 해결되지 않았다.

**최종 해결: PowerShell 및 Java 실행 인코딩 변경**

Windows PowerShell의 콘솔 문자 인코딩과 Java 프로그램의 문자 인코딩 설정을 변경하였다.

먼저 PowerShell에서 다음 명령어를 실행하였다.

```powershell
chcp 65001
```

`chcp 65001`은 Windows 콘솔의 코드 페이지를 UTF-8로 변경하는 명령어이다.

이후 Java 소스 파일을 컴파일할 때 UTF-8 옵션을 추가하였다.

```powershell
javac -encoding UTF-8 -cp "lib/mysql-connector-j-26.10.0.jar" -d out src/DBConnectionTest.java
```

마지막으로 Java 프로그램 실행 시에도 UTF-8 옵션을 지정하였다.

```powershell
java -Dfile.encoding=UTF-8 -cp "out;lib/mysql-connector-j-26.10.0.jar" DBConnectionTest
```

- `-encoding UTF-8` : Java 소스 파일을 UTF-8 인코딩으로 읽는다.
- `-Dfile.encoding=UTF-8` : Java 프로그램의 기본 문자 인코딩을 UTF-8로 지정한다.
- `-cp` : Java 프로그램 실행에 필요한 클래스와 외부 라이브러리의 경로를 지정한다.

위 설정을 적용한 후 다시 예약자 이름을 입력하여 검색한 결과, 한글 이름이 정상적으로 전달되고 해당 예약 정보가 출력되는 것을 확인하였다.

이번 오류 해결을 통해 데이터베이스뿐만 아니라 Java 소스 파일, 사용자 입력, 운영체제 콘솔의 문자 인코딩 설정도 중요하다는 점을 확인하였다.

![Day 8-7](result/day8_7.png)

### 구현 결과

- MySQL Connector/J 라이브러리 프로젝트에 추가
- Java와 MySQL 데이터베이스 JDBC 연동
- 환경변수를 이용한 데이터베이스 비밀번호 관리
- reservations 테이블 구조 확인
- Java에서 전체 예약 정보 조회
- 예약 날짜와 시작 시간을 기준으로 데이터 정렬
- 예약 정보 출력 형식 개선
- MySQL Workbench에서 실제 예약 데이터 확인
- PreparedStatement를 이용한 예약자 이름 검색 기능 구현
- 검색 결과가 없는 경우에 대한 예외 처리
- Windows PowerShell 및 Java UTF-8 인코딩 설정
- 한글 예약자 이름 검색 오류 해결

최종적으로 Java 프로그램에서 MySQL 데이터베이스에 직접 접속하여 전체 예약 정보를 조회하고, 예약자 이름을 입력하여 해당 사용자의 예약 내역을 검색할 수 있도록 구현하였다.


## Day 9. Spring Boot 웹 프로젝트 생성 및 실행 환경 구축

이번 단계에서는 기존 Java와 MySQL 기반의 회의실 예약 관리 시스템을 웹 서비스로 확장하기 위해 Spring Boot 프로젝트를 새롭게 생성하였다.

기존 프로젝트는 Java 콘솔 환경에서 실행되는 방식이었지만, 이번에는 여러 사용자가 웹 브라우저를 통해 회의실 예약 시스템에 접근할 수 있도록 Spring Boot 기반의 웹 프로젝트를 구축하였다.

Spring Initializr를 이용하여 프로젝트를 생성하고, 기존 GitHub 저장소 내부에 웹 프로젝트를 추가하였다. 또한 Java 실행 환경을 설정하고 Spring Boot 서버 실행 및 첫 웹페이지 출력까지 확인하였다.

### 1. Spring Initializr를 이용한 프로젝트 생성

Spring Boot 공식 프로젝트 생성 도구인 Spring Initializr를 이용하여 새로운 프로젝트를 생성하였다.

프로젝트 생성 시 다음과 같이 설정하였다.

- Project: Maven
- Language: Java
- Spring Boot: 4.2.1
- Group: com.meetingroom
- Artifact: meetingroom
- Name: meetingroom
- Package name: com.meetingroom.meetingroom
- Packaging: Jar
- Java: 21

필요한 기능을 사용하기 위해 Spring Web과 MySQL Driver 의존성을 추가하였다.

![Day 9](result/day9.png)

### 2. Spring Boot 프로젝트 다운로드 및 폴더 구성

Spring Initializr에서 Generate 버튼을 눌러 프로젝트 ZIP 파일을 생성하고 다운로드하였다.

![Day 9-1](result/day9_1.png)

다운로드한 ZIP 파일의 압축을 해제하고 프로젝트 내부에 중복으로 생성된 폴더 구조를 정리하였다.

이후 기존 GitHub 저장소와 연동된 프로젝트 폴더 내부에 `meetingroom_web` 폴더를 배치하였다.

최종 프로젝트 구조는 다음과 같다.

~~~text
meetingroom_reservation
│
├─ src
│  └─ 기존 Java 프로젝트
│
├─ lib
│  └─ mysql-connector-j-26.10.0.jar
│
├─ meetingroom_web
│  ├─ .mvn
│  ├─ src
│  ├─ .gitattributes
│  ├─ .gitignore
│  ├─ HELP.md
│  ├─ mvnw
│  ├─ mvnw.cmd
│  └─ pom.xml
│
└─ README.md
~~~

기존 Java 프로젝트를 유지하면서 Spring Boot 웹 프로젝트를 별도로 구성하였다.

![Day 9-2](result/day9_2.png)

### 3. Spring Boot 메인 클래스 확인

VS Code에서 `meetingroom_web` 프로젝트를 열고 Spring Boot의 기본 메인 클래스를 확인하였다.

파일 위치는 다음과 같다.

`src/main/java/com/meetingroom/meetingroom/MeetingroomApplication.java`

해당 클래스에는 `@SpringBootApplication` 어노테이션과 `SpringApplication.run()` 메서드가 포함되어 있다.

이를 통해 Spring Boot 애플리케이션을 실행할 수 있다.

![Day 9-3](result/day9_3.png)

### 4. Java 실행 환경 설정 문제 해결

Spring Boot를 실행하기 위해 다음 명령어를 입력하였다.

~~~powershell
.\mvnw.cmd spring-boot:run
~~~

하지만 처음 실행했을 때 JAVA_HOME 환경변수가 올바르게 설정되어 있지 않아 실행 오류가 발생하였다.

~~~text
The JAVA_HOME environment variable is not defined correctly,
this environment variable is needed to run this program.
~~~

![Day 9-4](result/day9_4.png)

오류 원인을 확인하기 위해 Java 설치 경로를 확인하고 PowerShell에서 JAVA_HOME 환경변수와 PATH를 설정하였다.

사용 중인 JDK 27의 설치 경로는 다음과 같다.

`C:\nsu_work\meetingroom_reservation\src\oracleJdk-27`

PowerShell에서 다음 명령어를 실행하였다.

~~~powershell
$env:JAVA_HOME = "C:\nsu_work\meetingroom_reservation\src\oracleJdk-27"

$env:Path = "$env:JAVA_HOME\bin;$env:Path"
~~~

이후 `java -version` 명령어를 실행하여 Java 27이 정상적으로 인식되는 것을 확인하였다.

![Day 9-5](result/day9_5.png)

### 5. Spring Boot 서버 실행

Java 실행 환경 설정을 완료한 후 Spring Boot 프로젝트 폴더로 이동하여 서버를 실행하였다.

~~~powershell
cd C:\nsu_work\meetingroom_reservation\meetingroom_web

.\mvnw.cmd spring-boot:run
~~~

처음에는 터미널이 프로젝트 폴더가 아닌 다른 위치에 있어 `mvnw.cmd` 파일을 찾지 못하는 오류가 발생하였다.

~~~text
CommandNotFoundException
~~~

현재 터미널의 작업 경로를 확인한 후 Spring Boot 프로젝트 폴더로 이동하여 문제를 해결하였다.

서버 실행 후 다음과 같은 메시지를 확인하였다.

~~~text
Tomcat started on port 8080 (http)

Started MeetingroomApplication
~~~

이를 통해 Spring Boot 서버가 정상적으로 실행되었으며, 기본 포트 번호인 8080을 통해 웹 서비스에 접근할 수 있음을 확인하였다.

![Day 9-6](result/day9_6.png)

### 6. 첫 번째 웹페이지 생성 및 출력

Spring Boot 서버 실행을 확인한 후 웹 브라우저에 표시할 첫 번째 HTML 파일을 생성하였다.

파일 위치는 다음과 같다.

`src/main/resources/static/index.html`

Spring Boot에서는 `static` 폴더 내부에 HTML 파일을 배치하면 정적 웹페이지로 제공할 수 있다.

첫 화면에는 다음과 같은 내용을 구성하였다.

- 회의실 예약 시스템 제목
- 환영 문구
- 회의실 예약 안내
- 예약하기 버튼
- 하단 안내 문구

HTML 내부에 CSS를 작성하여 화면의 배경색, 글자 크기, 카드 디자인, 버튼 스타일 등을 설정하였다.

이후 브라우저에서 다음 주소로 접속하였다.

`http://localhost:8080`

### 7. HTML 한글 인코딩 오류 해결

첫 웹페이지를 출력하는 과정에서 HTML 파일의 한글이 정상적으로 표시되지 않는 문제가 발생하였다.

PowerShell에서 `Get-Content` 명령어로 HTML 파일을 확인했을 때 한글이 깨져 보이는 현상도 확인하였다.

문제를 해결하기 위해 VS Code에서 `index.html` 파일을 열고 오른쪽 아래의 파일 인코딩 설정을 확인하였다.

이후 다음 과정을 진행하였다.

1. VS Code 오른쪽 아래의 인코딩 표시 부분을 클릭하였다.
2. `Save with Encoding`을 선택하였다.
3. `UTF-8` 인코딩을 선택하여 파일을 저장하였다.
4. 브라우저에서 `Ctrl + Shift + R`을 눌러 강력 새로고침을 진행하였다.

그 결과 한글이 정상적으로 표시되었으며 첫 번째 웹페이지 출력에 성공하였다.

### 8. 웹 브라우저에서 첫 화면 실행 확인

Spring Boot 서버를 정상적으로 실행하고 웹 브라우저에서 회의실 예약 시스템의 첫 화면이 출력되는 것을 확인하였다.

기존 Java 콘솔 기반 프로젝트에서 Spring Boot 기반 웹 프로젝트로 확장하기 위한 첫 번째 환경 구축을 완료하였다.

![Day 9-7](result/day9_7.png)

### 구현 결과

- Spring Initializr를 이용한 Spring Boot 프로젝트 생성
- Spring Web 및 MySQL Driver 의존성 추가
- 기존 GitHub 저장소에 Spring Boot 웹 프로젝트 추가
- VS Code에서 Spring Boot 프로젝트 환경 구성
- JAVA_HOME 및 PATH 환경변수 설정
- Java 27 실행 환경 확인
- Spring Boot 서버 실행 및 Tomcat 8080 포트 구동 확인
- 프로젝트 경로 오류 해결 및 서버 실행 성공
- static 폴더에 index.html 파일 생성
- HTML과 CSS를 이용한 첫 웹페이지 구성
- UTF-8 인코딩 설정을 통한 한글 깨짐 문제 해결
- localhost:8080 접속 및 첫 웹페이지 출력 확인

## Day 10. 회의실 예약 페이지 구현 및 JavaScript 기능 추가

이번 단계에서는 회의실 예약 시스템의 웹 화면을 개선하고 실제 예약 신청을 위한 페이지를 구현하였다.

기존 메인 화면에 표시된 회의실 목록을 카드 형태로 구성하고, 각 회의실의 예약하기 버튼을 통해 예약 신청 페이지로 이동할 수 있도록 연결하였다.

또한 URL을 이용하여 선택한 회의실 정보를 예약 페이지에 전달하고, JavaScript를 활용하여 예약 입력값을 검증하는 기능을 추가하였다.

### 1. 회의실 목록 및 카드 디자인 구성

기존 메인 화면에 회의실 목록 영역을 추가하고 CSS Grid를 활용하여 회의실 카드를 3열로 배치하였다.

각 회의실 카드는 회의실 이름, 공간 설명, 수용 인원 및 예약하기 버튼으로 구성하였다.

회의실 카드는 CSS를 이용하여 배경색, 여백, 모서리 둥글기 및 그림자 효과를 적용하였다.

![Day 10](result/day10.png)

### 2. 회의실 카드 화면 출력 확인

CSS 디자인을 적용한 후 웹 브라우저에서 회의실 1, 회의실 2, 회의실 3이 카드 형태로 정상적으로 표시되는지 확인하였다.

각 회의실의 정보와 예약하기 버튼이 화면에 표시되는 것을 확인하였다.

![Day 10-1](result/day10_1.png)

### 3. 예약하기 버튼과 예약 페이지 연결

각 회의실 카드에 있는 예약하기 버튼을 클릭하면 예약 신청 페이지인 `reservation.html`로 이동하도록 수정하였다.

JavaScript의 `location.href`를 이용하여 예약 페이지로 이동할 때 선택한 회의실 정보를 URL에 함께 전달하도록 구성하였다.

![Day 10-2](result/day10_2.png)

### 4. 예약 신청 페이지 구현

`reservation.html` 파일을 생성하여 회의실 예약 신청 화면을 구성하였다.

예약 신청에 필요한 입력 항목은 다음과 같이 구성하였다.

- 회의실 선택
- 예약자 이름
- 예약 날짜
- 시작 시간
- 종료 시간
- 예약 신청 버튼

또한 메인 화면으로 돌아갈 수 있는 버튼을 추가하였다.

![Day 10-3](result/day10_3.png)

### 5. 예약 신청 페이지 CSS 디자인 적용

예약 신청 페이지의 디자인을 별도로 관리하기 위해 `reservation.css` 파일을 생성하였다.

HTML과 CSS를 분리하여 화면 구조와 디자인을 독립적으로 관리할 수 있도록 구성하였다.

주요 디자인 작업은 다음과 같다.

- 전체 페이지 배경색 및 기본 스타일 설정
- 헤더 영역 디자인
- 예약 신청 카드 중앙 배치
- 입력 항목 및 입력창 디자인
- 예약 신청 버튼 디자인
- 메인 화면 이동 버튼 디자인
- 모바일 화면 대응을 위한 반응형 CSS 적용

### 6. 선택한 회의실 정보 자동 적용 기능 구현

메인 화면에서 선택한 회의실 정보를 예약 신청 페이지에 자동으로 적용하기 위해 JavaScript 코드를 추가하였다.

`URLSearchParams`를 이용하여 URL에 전달된 회의실 정보를 가져오고, 해당 정보를 회의실 선택 항목에 자동으로 적용하도록 구현하였다.

![Day 10-4](result/day10_4.png)

### 7. 회의실 번호 자동 선택 결과 확인

메인 화면에서 각 회의실의 예약하기 버튼을 클릭한 후 예약 신청 페이지로 이동하여 선택한 회의실 번호가 자동으로 적용되는지 확인하였다.

회의실별로 전달된 정보가 예약 신청 화면에 정상적으로 표시되는 것을 확인하였다.

![Day 10-5](result/day10_5.png)

### 8. 예약 신청 입력값 검증 기능 구현

예약 신청 과정에서 필수 입력 항목이 누락되지 않도록 `reservation.js` 파일을 생성하였다.

JavaScript의 이벤트 리스너를 이용하여 예약 신청 버튼 클릭 시 입력값을 검사하도록 구현하였다.

주요 검증 항목은 다음과 같다.

- 회의실 선택 여부 확인
- 예약자 이름 입력 여부 확인
- 예약 날짜 선택 여부 확인
- 시작 시간 및 종료 시간 입력 여부 확인
- 종료 시간이 시작 시간보다 늦은지 확인

입력값이 누락되거나 예약 시간이 올바르지 않은 경우 안내 메시지가 출력되도록 구성하였다.

![Day 10-6](result/day10_6.png)

### 9. JavaScript 파일과 HTML 연결

작성한 JavaScript 기능을 예약 신청 페이지에서 사용할 수 있도록 `reservation.html`에 `reservation.js` 파일을 연결하였다.

이를 통해 예약 신청 페이지에서 JavaScript 코드가 실행될 수 있도록 구성하였다.

### 10. 예약자 이름 입력 검증 확인

예약자 이름을 입력하지 않은 상태에서 예약 신청 버튼을 클릭하여 안내 메시지가 정상적으로 출력되는지 확인하였다.

![Day 10-7](result/day10_7.png)

### 11. 예약 날짜 입력 검증 확인

예약 날짜를 선택하지 않은 상태에서 예약 신청 버튼을 클릭하여 날짜 입력 안내 메시지가 출력되는지 확인하였다.

![Day 10-8](result/day10_8.png)

### 12. 시작 시간 입력 검증 확인

시작 시간을 입력하지 않은 상태에서 예약 신청 버튼을 클릭하여 시작 시간 입력 안내 메시지가 출력되는지 확인하였다.

![Day 10-9](result/day10_9.png)

### 13. 종료 시간 입력 검증 확인

종료 시간을 입력하지 않은 상태에서 예약 신청 버튼을 클릭하여 종료 시간 입력 안내 메시지가 출력되는지 확인하였다.

![Day 10-10](result/day10_10.png)

### 구현 결과

- 회의실 목록을 3열 카드 형태로 구성
- CSS Grid를 활용한 회의실 카드 배치
- 회의실 카드 디자인 및 스타일 적용
- 회의실별 예약하기 버튼 추가
- 예약 신청 페이지 `reservation.html` 생성
- 예약 신청 페이지 전용 `reservation.css` 생성
- 예약 신청 페이지 디자인 구성
- URL을 이용한 회의실 정보 전달 기능 구현
- JavaScript를 이용한 회의실 번호 자동 선택 기능 구현
- 예약 입력값 검증을 위한 `reservation.js` 파일 생성
- `reservation.html`과 `reservation.js` 파일 연동
- 예약자 이름 및 예약 날짜 입력 여부 검증
- 시작 시간 및 종료 시간 입력 여부 검증
- 종료 시간이 시작 시간보다 늦은지 확인하는 기능 구현
- 필수 입력 항목 누락 시 안내 메시지 출력 확인
- 예약 신청 페이지 이동 및 입력값 검증 기능 테스트 완료