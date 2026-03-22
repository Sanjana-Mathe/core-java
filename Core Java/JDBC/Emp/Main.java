import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException  {

        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1: EmployeeCRUD.addEmployee(); 
                break;

                case 2: EmployeeCRUD.viewEmployees(); 
                break;

                case 3: EmployeeCRUD.updateEmployee(); 
                break;

                case 4: EmployeeCRUD.deleteEmployee(); 
                break;

                case 5: System.out.println("Exit..."); 
                break;
                
                default: System.out.println("Invalid Choice");
            }
        } while (ch != 5);
    }
}






/*
 * calling
 * DB connection
 * Data operations CRUD
 * Data members
 */