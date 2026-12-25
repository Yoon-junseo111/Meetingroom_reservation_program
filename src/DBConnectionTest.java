
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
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

        // 2. 데이터베이스 연결 및 SQL 실행
        try (
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement()
        ) {

            System.out.println("MySQL 데이터베이스 연결 성공!");

            // 3. 회의실 정보 조회 SQL
            String sql = "SELECT * FROM rooms";

            // 4. SQL 실행 및 조회 결과 저장
            try (ResultSet rs = stmt.executeQuery(sql)) {

                // 5. 테이블 컬럼 정보 확인
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();

                System.out.println("\n[회의실 목록]");

                // 6. 컬럼 이름 출력
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(metaData.getColumnName(i) + "\t");
                }

                System.out.println();

                // 7. 조회된 데이터 출력
                while (rs.next()) {

                    for (int i = 1; i <= columnCount; i++) {
                        System.out.print(rs.getString(i) + "\t");
                    }

                    System.out.println();
                }
            }

        } catch (SQLException e) {

            // 8. 데이터베이스 오류 출력
            System.out.println("데이터 조회 실패!");
            e.printStackTrace();
        }
    }
}
