public class meth_over_02 {

    void setDetails(String name) {
        System.out.println("Name: " + name);
    }

    void setDetails(String name, int age) {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    void setDetails(String name, int age, String grade) {
        System.out.println("Name: " + name + ", Age: " + age + ", Grade: " + grade);
    }

    public static void main(String[] args) {
        meth_over_02 s = new meth_over_02();
        s.setDetails("John");
        s.setDetails("John", 18);
        s.setDetails("John", 18, "A");
    }
}


