import java.sql.*;

public class JdbcExample {

    public static void main(String[] args) {

        try {

            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");



            // Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Clg",
                    "root",
                    "happy_root111"
            );



            // Query
            Statement stmt = con.createStatement();


            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            
            System.out.println("ID  Name   Course   City   CGPA");
            System.out.println("-----------------------------------");



            while(rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String course = rs.getString("course");
                String city = rs.getString("city");
                double cgpa = rs.getDouble("cgpa");

                System.out.println(id+"  "+name+"  "+course+"  "+city+"  "+cgpa);
            }



            con.close();



        } 
        
        catch(Exception e) {
            System.out.println(e);
        }
    }
}