import java.sql.*;

public class UpdateEmployee {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/company",
                    "root",
                    "happy_root111"
            );

            

            String sql = "UPDATE employee SET salary = ? WHERE emp_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 95000);   // New Salary
            ps.setInt(2, 2);       // emp_id

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Record Updated Successfully!");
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