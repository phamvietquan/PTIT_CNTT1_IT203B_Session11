/*
if không đủ vì: Không duyệt hết dữ liệu, Chỉ xử lý 1 bản ghi, Không đáp ứng yêu cầu “in danh sách”
*/
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

    public class B2_SS011_IT203B {
        public static void main(String[] args) {

            String url = "jdbc:mysql://localhost:3306/pharmacy_db?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "quan2908";

            try {
                Connection conn = DriverManager.getConnection(url, user, password);

                Statement stmt = conn.createStatement();

                ResultSet rs = stmt.executeQuery("SELECT medicine_name, stock FROM Pharmacy");

                boolean hasData = false;

                while (rs.next()) {
                    hasData = true;

                    String name = rs.getString("medicine_name");
                    int stock = rs.getInt("stock");

                    System.out.println("Thuốc: " + name + " | Tồn kho: " + stock);
                }

                if (!hasData) {
                    System.out.println("Không có dữ liệu");
                }

                rs.close();
                stmt.close();
                conn.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

