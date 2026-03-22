import java.sql.*;

public class DBConnection {
    public static Connection getCon() {
        Connection con = null;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_db",
                "root",
                "happy_root111"
            );
        } 
        
        catch (Exception e) {
            System.out.println(e);
        }
        
        return con;
    }
}
