
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnectionTest {

    public static void main(String[] args) {

        // 1. MySQL 데이터베이스 접속 정보
        String url = "jdbc:mysql://localhost:3306/meetingroom_db?serverTimezone=Asia/Seoul";
        String user = "root";

        // 비밀번호는 환경변수에서 가져오기
        String password = System.getenv("MYSQL_PASSWORD");

        // 비밀번호가 설정되지 않았을 때
        if (password == null || password.isEmpty()) {
            System.out.println("MySQL 비밀번호가 설정되지 않았습니다.");
            return;
        }

        // 2. 데이터베이스 연결
        try (
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement()
        ) {

            System.out.println("MySQL 데이터베이스 연결 성공!");

            // 3. 예약 날짜와 시작 시간을 기준으로 정렬하여 조회
            String sql = "SELECT * FROM reservations ORDER BY reservation_date, start_time";

            // 4. SQL 실행 및 조회 결과 저장
            try (ResultSet rs = stmt.executeQuery(sql)) {

                System.out.println("\n================================");
                System.out.println("          회의실 예약 목록");
                System.out.println("================================");

                // 5. 조회된 예약 정보를 확인
                boolean hasReservation = false;

                while (rs.next()) {

                    hasReservation = true;

                    // 6. 예약 정보 가져오기
                    int reservationId = rs.getInt("reservation_id");
                    String userName = rs.getString("user_name");
                    int roomId = rs.getInt("room_id");

                    String reservationDate =
                        rs.getDate("reservation_date").toString();

                    String startTime =
                        rs.getTime("start_time").toString().substring(0, 5);

                    String endTime =
                        rs.getTime("end_time").toString().substring(0, 5);

                    // 7. 예약 정보 출력
                    System.out.println("\n--------------------------------");
                    System.out.println("예약 번호: " + reservationId);
                    System.out.println("예약자: " + userName);
                    System.out.println("회의실: " + roomId + "번");
                    System.out.println("예약 날짜: " + reservationDate);
                    System.out.println("예약 시간: " + startTime + " ~ " + endTime);
                    System.out.println("--------------------------------");
                }

                // 8. 예약 정보가 없는 경우
                if (!hasReservation) {
                    System.out.println("등록된 예약 정보가 없습니다.");
                }
            }

        } catch (SQLException e) {

            // 9. 데이터베이스 오류 처리
            System.out.println("데이터 조회 중 오류가 발생했습니다.");
            e.printStackTrace();
        }
    }
}
