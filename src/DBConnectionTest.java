
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionTest {

    public static void main(String[] args) {

        // 1. MySQL 데이터베이스 접속 정보
        String url = "jdbc:mysql://localhost:3306/meetingroom_db?serverTimezone=Asia/Seoul";
        String user = "root";

        // MySQL 설치 시 설정한 root 비밀번호 입력
        String password = "wnstj2580!";

        // 2. 데이터베이스 연결 시도
        try {

            Connection conn = DriverManager.getConnection(url, user, password);

            // 3. 연결 성공 메시지 출력
            System.out.println("MySQL 데이터베이스 연결 성공!");

            // 4. 연결 종료
            conn.close();

        } catch (SQLException e) {

            // 5. 연결 실패 시 오류 출력
            System.out.println("MySQL 데이터베이스 연결 실패!");
            e.printStackTrace();

        }
    }
}
