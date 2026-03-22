import java.sql.*;

public class InsertEmployee {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/company",
                    "root",
                    "happy_root111"
            );


            
            String sql = "INSERT INTO employee VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 6);
            ps.setString(2, "Rohan");
            ps.setString(3, "IT");
            ps.setInt(4, 75000);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Record Inserted Successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}