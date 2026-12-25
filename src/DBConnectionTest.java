
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class DBConnectionTest {

    public static void main(String[] args) {

        // 1. MySQL 데이터베이스 접속 정보
        String url = "jdbc:mysql://localhost:3306/meetingroom_db?serverTimezone=Asia/Seoul&characterEncoding=UTF-8";
        String user = "root";

        // 비밀번호는 환경변수에서 가져오기
        String password = System.getenv("MYSQL_PASSWORD");

        // 비밀번호가 설정되지 않았을 때
        if (password == null || password.isEmpty()) {
            System.out.println("MySQL 비밀번호가 설정되지 않았습니다.");
            return;
        }

        // 2. 검색할 예약자 이름 입력받기
        Scanner scanner = new Scanner(System.in, "UTF-8");

        System.out.println("================================");
        System.out.println("          예약자 검색");
        System.out.println("================================");
        System.out.print("검색할 예약자 이름을 입력하세요: ");

        String searchName = scanner.nextLine().trim();

        // 검색어가 비어 있는 경우
        if (searchName.isEmpty()) {
            System.out.println("예약자 이름을 입력해 주세요.");
            return;
        }

        // 3. 데이터베이스 연결
        try (
            Connection conn = DriverManager.getConnection(url, user, password)
        ) {

            System.out.println("\nMySQL 데이터베이스 연결 성공!");

            // 4. 예약자 이름으로 검색하는 SQL
            String sql = "SELECT * FROM reservations "
                       + "WHERE user_name = ? "
                       + "ORDER BY reservation_date, start_time";

            // 5. PreparedStatement 생성
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

                // 6. 검색할 이름 설정
                pstmt.setString(1, searchName);

                // 7. SQL 실행 및 결과 저장
                try (ResultSet rs = pstmt.executeQuery()) {

                    System.out.println("\n================================");
                    System.out.println("[" + searchName + " 예약 내역]");
                    System.out.println("================================");

                    boolean hasReservation = false;

                    // 8. 검색 결과 출력
                    while (rs.next()) {

                        hasReservation = true;

                        int reservationId = rs.getInt("reservation_id");
                        String userName = rs.getString("user_name");
                        int roomId = rs.getInt("room_id");

                        String reservationDate =
                            rs.getDate("reservation_date").toString();

                        String startTime =
                            rs.getTime("start_time").toString().substring(0, 5);

                        String endTime =
                            rs.getTime("end_time").toString().substring(0, 5);

                        System.out.println("\n--------------------------------");
                        System.out.println("예약 번호: " + reservationId);
                        System.out.println("예약자: " + userName);
                        System.out.println("회의실: " + roomId + "번");
                        System.out.println("예약 날짜: " + reservationDate);
                        System.out.println("예약 시간: " + startTime + " ~ " + endTime);
                        System.out.println("--------------------------------");
                    }

                    // 9. 검색 결과가 없는 경우
                    if (!hasReservation) {
                        System.out.println("해당 예약자의 예약 정보가 없습니다.");
                    }
                }
            }

        } catch (SQLException e) {

            // 10. 데이터베이스 오류 처리
            System.out.println("예약 검색 중 오류가 발생했습니다.");
            e.printStackTrace();
        }
    }
}
