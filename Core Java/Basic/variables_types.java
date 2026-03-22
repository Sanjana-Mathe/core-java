class variables_types {
    static String company = "TCS";   // static variable
    int empId;                       // instance variable

    void show() {
        int salary = 30000;          // local variable
        System.out.println(company);
        System.out.println(empId);
        System.out.println(salary);
    }

    public static void main(String[] args) {
        variables_types d = new variables_types();
        d.empId = 101;
        d.show();
    }
}
