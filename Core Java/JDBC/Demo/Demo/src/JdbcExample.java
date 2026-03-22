import java.sql.*;

public class JdbcExample {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "happy_root111";



        try {
            // 1. Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");



            // 2. Create Connection
            Connection con = DriverManager.getConnection(url, user, password);



            // 3. Create Statement
            Statement stmt = con.createStatement();



            // 4. Execute Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            

            // 5. Display Output
            System.out.println("ID   NAME     MARKS");
            System.out.println("--------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "    " +
                    rs.getString("name") + "    " +
                    rs.getInt("marks")
                );
            }
            

            // 6. Close Connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
