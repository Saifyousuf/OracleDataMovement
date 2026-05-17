import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class OracleDataMovement {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
        String username = "student";
        String password = "student123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Connected successfully!");

            Statement stmt = con.createStatement();

            //  STUDENT_MAIN 
            int deleted = stmt.executeUpdate("DELETE FROM STUDENT_MAIN");
            System.out.println("🗑️ Deleted " + deleted + " old rows from STUDENT_MAIN");

            //  STUDENT_TEMP 
            int inserted = stmt.executeUpdate("INSERT INTO STUDENT_MAIN SELECT * FROM STUDENT_TEMP");
            System.out.println("✅ " + inserted + " rows moved successfully!");

            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}