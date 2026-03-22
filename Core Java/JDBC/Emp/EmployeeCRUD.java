import java.sql.*;
import java.util.Scanner;

public class EmployeeCRUD {

    public static void addEmployee() throws SQLException {
        Connection con = DBConnection.getCon();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter id : ");
        int id = sc.nextInt();


        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter Department: ");
        String dept = sc.next();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO employees(id, name, salary, department) VALUES(?,?,?,?)"
        );

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setDouble(3, salary);
        ps.setString(4, dept);

        ps.executeUpdate();
        System.out.println("Employee Added!");
    }


    public static void viewEmployees() throws SQLException {
        Connection con = DBConnection.getCon();
        
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");

        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + "  " +
                rs.getString("name") + "  " +
                rs.getDouble("salary") + "  " +
                rs.getString("department")
            );
        }
    }


    public static void updateEmployee() throws SQLException  {
        Connection con = DBConnection.getCon();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();

        System.out.print("Enter New Name: ");
        String name = sc.next();

        System.out.print("Enter New Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter New Department: ");
        String dept = sc.next();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE employees SET name=?, salary=?, department=? WHERE id=?"
        );

        ps.setString(1, name);
        ps.setDouble(2, salary);
        ps.setString(3, dept);
        ps.setInt(4, id);

        ps.executeUpdate();
        System.out.println("Employee Updated!");
    }


    public static void deleteEmployee() throws SQLException  {
        Connection con = DBConnection.getCon();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM employees WHERE id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Employee Deleted!");
    }
}
