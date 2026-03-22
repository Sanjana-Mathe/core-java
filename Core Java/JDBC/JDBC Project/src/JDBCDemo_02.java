import java.sql.*;


/*
    driver load
    conn established
    statement create
    excute - query 
    conn close

*/

class JDBCDemo_02{
    public static void main(String[] args) {
        try {

            // driver load
        Class.forName("com.mysql.cj.jdbc.Driver");


            // connection estabilsh
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/",
                "root",
                "happy_root111"
            );


            // statement create
        Statement st = con.createStatement();

        String qurey1 = "create database balebale";
        st.execute(qurey1);
        

        System.out.println("Database successfully created. ");

        con.close();
    }


    catch(Exception e) {
        e.printStackTrace();
    }


    }
}

