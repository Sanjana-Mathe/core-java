class Student {
    public String name = "Omkar";
    private int age = 21;

    // Getter method
    public int getAge() {
        return age;
    }

    // Setter method (using 'this' keyword)
    public void setAge(int sage) {
        this.age = sage; // 'this.age' = instance variable, 'sage' = parameter
    }

    // Display details
    public void show() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class encap_02 {
    public static void main(String[] args) {
        Student s1 = new Student();

        s1.setAge(25);  
        s1.show();      

        System.out.println("Student Age using getter: " + s1.getAge());
    }
}
