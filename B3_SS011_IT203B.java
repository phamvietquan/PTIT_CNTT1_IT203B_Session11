import java.sql.Connection;
import java.sql.PreparedStatement;

public class B3_SS011_IT203B {
    public static void updateBedStatus(Connection conn, String bedId) {
        String sql = "UPDATE Beds SET bed_status = ? WHERE bed_id = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "Occupied");
            ps.setString(2, bedId);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.out.println(" Mã giường không tồn tại!");
            } else {
                System.out.println(" Cập nhật giường thành công!");
            }

        } catch (Exception e) {
            System.out.println(" Lỗi khi cập nhật: " + e.getMessage());
        }
    }
}
