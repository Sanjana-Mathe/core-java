import java.sql.*;

public class page_01 {

    // create database

    public void create_database(String dbName) {
        try {

        Class.forName("com.mysql.cj.jdbc.Driver");


        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/",
                "root",
                "happy_root111"
            );


        Statement st = con.createStatement();

        String qurey1 = "create database " + dbName;
        st.execute(qurey1);
        

        System.out.println("Database successfully created : " + dbName);

        con.close();
    }

    catch(Exception e) {
        e.printStackTrace();
    }

    }



    public void create_table(String dbName) {
        try {

        Class.forName("com.mysql.cj.jdbc.Driver");


        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/" + dbName,
                "root",
                "happy_root111"
            );


        Statement st = con.createStatement();

        String query = "CREATE TABLE IF NOT EXISTS students (" +
                           "id INT PRIMARY KEY AUTO_INCREMENT, " +
                           "name VARCHAR(50), " +
                           "age INT)";
        st.execute(query);
        

        System.out.println("Table successfully created. ");

        con.close();
    }
    

    catch(Exception e) {
        e.printStackTrace();
    }
    }



    public void insert_data(String dbName, String name, int age) {
        try {

        Class.forName("com.mysql.cj.jdbc.Driver");


        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/" + dbName,
                "root",
                "happy_root111"
            );

        Statement st = con.createStatement();

        String query = "INSERT INTO students (name, age) VALUES ('" + name + "', " + age + ")";
        st.executeUpdate(query);
        System.out.println("Inserted data: " + name);

        }
        
        catch (Exception e) {
            e.printStackTrace();
        }

    }  



    public void read_data(String dbName) {
        try {

        Class.forName("com.mysql.cj.jdbc.Driver");


        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/" + dbName,
                "root",
                "happy_root111"
            );


        String sql = "SELECT * FROM students";
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n--- Student Records ---");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") +
                                ", Name: " + rs.getString("name") +
                                ", Age: " + rs.getInt("age"));
            }

        }
        
        catch (Exception e) {
            e.printStackTrace();
        }

    }  



    public void update_data(String dbName, int id, int newAge) {
        try {

        Class.forName("com.mysql.cj.jdbc.Driver");


        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/" + dbName,
                "root",
                "happy_root111"
            );


        
        Statement st = con.createStatement() ;

            String query = "UPDATE students SET age = " + newAge + " WHERE id = " + id;
            st.executeUpdate(query);
            System.out.println("Updated ID: " + id + " age : "+newAge);

        }
        
        catch (Exception e) {
            e.printStackTrace();
        }










    } 



    public void delete_data(String dbName, int id) {
        try {

        Class.forName("com.mysql.cj.jdbc.Driver");


        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/" + dbName,
                "root",
                "happy_root111"
            );


        
        Statement st = con.createStatement() ;

        String query = "DELETE FROM students WHERE id = " + id;
        st.executeUpdate(query);
        System.out.println("Deleted ID: " + id);

        }
        
        catch (Exception e) {
            e.printStackTrace();
        }



        






    } 

}
