import java.sql.*;

public class DeleteEmployee {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/company",
                    "root",
                    "happy_root111"
            );

            String sql = "DELETE FROM employee WHERE emp_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 6);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Record Deleted Successfully!");
            } else {
                System.out.println("Record Not Found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}