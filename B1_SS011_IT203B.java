import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class B1_SS011_IT203B {
    private static final String URL =
            "jdbc:mysql://localhost:3306/pharmacy_db?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = "quan2908";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void closeConnection(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

/*
1. Rò rỉ kết nối (Connection Leak)
Mỗi lần gọi tạo một Connection mới nhưng không đóng lại → các kết nối bị giữ lại trong hệ thống.
2. Làm cạn kiệt tài nguyên hệ thống
3. Ảnh hưởng hệ thống 24/7
4. Không kiểm soát được kết nối
5. Hard-code cấu hình (kém bảo trì)
*/