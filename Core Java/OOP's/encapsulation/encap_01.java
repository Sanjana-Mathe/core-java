// Encapsulation = Data hiding + Access Control 

class Student {
    
    public String name = "Omkar";
    private int age = 30;

    

    //  Public getter method (to read data)
    public int getAge() {
        return age;
    }


    //  Public setter method (to modify data)
    public void setAge(int newAge) {
        age = newAge;
    }
}


public class encap_01 {
    public static void main(String[] args) {
        Student s1 = new Student();

        // Accessing private variables via methods
        
        s1.setAge(21);

        System.out.println("Student Name: " + s1.name);
        System.out.println("Student Age: " + s1.getAge());



    }
}
