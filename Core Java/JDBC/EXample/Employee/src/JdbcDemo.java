import java.sql.*;

public class JdbcDemo {
    public static void main(String[] args) throws SQLException{
        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");


            // 2. Create Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company",
                "root",
                "happy_root111"
            );


            // 3. Create Statement
            Statement stmt = con.createStatement();


            // read

            // 4. Execute Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM employee");


            
            // 5. Process Result
            while (rs.next()) {
                System.out.println(
                    rs.getInt("emp_id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("department") + " "+
                    rs.getInt("salary")
                );
            }


            // Insert

            // String insertSql = "INSERT INTO employee VALUES (?, ?, ?, ?)";
            // PreparedStatement ps = con.prepareStatement(insertSql);

            // ps.setInt(1, 5);
            // ps.setString(2, "Amit");
            // ps.setString(3, "HR");
            // ps.setInt(4, 88000);   

            // ps.executeUpdate();
            // System.out.println("Record Inserted\n");


            // update

            


            // rs = stmt.executeQuery("SELECT * FROM employee");

            // System.out.println("Employee Data:");
            // while (rs.next()) {
            //     System.out.println(
            //             rs.getInt("emp_id") + " | " +
            //             rs.getString("name") + " | " +
            //             rs.getString("department") + " | " +
            //             rs.getInt("salary")
            //     );
            // }


            // update

            String updateSql = "UPDATE employee SET salary = ? WHERE emp_id = ?";
            PreparedStatement psUpdate = con.prepareStatement(updateSql);

            psUpdate.setInt(1, 90000);  // New Salary
            psUpdate.setInt(2, 1);      // emp_id

            int rowsAffected = psUpdate.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("\nRecord Updated Successfully\n");
            }

            
            rs = stmt.executeQuery("SELECT * FROM employee");

            System.out.println("After Update:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("department") + " | " +
                        rs.getInt("salary")
                );
            }


            // 6. Close Connection
            con.close();
            rs.close();
            // ps.close();
            stmt.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
