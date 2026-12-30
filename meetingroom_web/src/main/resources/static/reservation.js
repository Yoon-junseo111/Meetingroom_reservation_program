// 예약 신청 폼 가져오기
const reservationForm = document.getElementById("reservationForm");

// 예약 신청 버튼 클릭 이벤트
reservationForm.addEventListener("submit", function(event) {

    // 기본 폼 제출 동작 방지
    event.preventDefault();

    // 입력한 예약 정보 가져오기
    const roomName = document.getElementById("roomName").value;
    const userName = document.getElementById("userName").value;
    const reservationDate = document.getElementById("reservationDate").value;
    const startTime = document.getElementById("startTime").value;
    const endTime = document.getElementById("endTime").value;

    // 회의실 선택 확인
    if (roomName === "") {
        alert("회의실을 선택해 주세요.");
        return;
    }

    // 예약자 이름 확인
    if (userName.trim() === "") {
        alert("예약자 이름을 입력해 주세요.");
        return;
    }

    // 예약 날짜 확인
    if (reservationDate === "") {
        alert("예약 날짜를 선택해 주세요.");
        return;
    }

    // 시작 시간과 종료 시간 확인
    if (startTime === "" || endTime === "") {
        alert("예약 시간을 입력해 주세요.");
        return;
    }

    // 종료 시간이 시작 시간보다 늦은지 확인
    if (endTime <= startTime) {
        alert("종료 시간은 시작 시간보다 늦어야 합니다.");
        return;
    }

    // 예약 정보 확인
    alert(
        "예약 신청 정보\n\n" +
        "회의실: " + roomName + "\n" +
        "예약자: " + userName + "\n" +
        "예약 날짜: " + reservationDate + "\n" +
        "시작 시간: " + startTime + "\n" +
        "종료 시간: " + endTime
    );
});