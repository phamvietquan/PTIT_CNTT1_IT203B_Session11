import java.sql.PreparedStatement;
import java.sql.ResultSet;

/*
full_name = '' OR '1'='1'
full_name = '' → có thể sai
'1'='1' → LUÔN TRUE
*/

public class B4_SS011_IT203B {
    String sql = "SELECT * FROM Patients WHERE full_name = ?";

    PreparedStatement ps = conn.prepareStatement(sql);
    ps.setString(1, patientName);
    ResultSet rs = ps.executeQuery();
}
