class Employee {

    // Access Specifiers
    private int empId;          // private variable
    public String name;         // public variable
    protected double salary;    // protected variable
    String department;          // default access


    // Setter method (to set private variable)
    public void setEmpId(int id) {
        empId = id;
    }


    // Getter method (to get private variable)
    public int getEmpId() {
        return empId;
    }

    
    // Method to display data
    public void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e1 = new Employee();

        // Accessing variables
        e1.setEmpId(101);      // accessing private via setter
        e1.name = "Omkar";
        e1.salary = 50000;
        e1.department = "IT";

        e1.display();
    }
}