
public class AccessExample {
    private int privateVar = 10;     // private
    int defaultVar = 20;             // default
    protected int protectedVar = 30; // protected
    public int publicVar = 40;       // public


// default access specifier and keyword is differrent




    public void display() {
        System.out.println("Private: " + privateVar);
        System.out.println("Default: " + defaultVar);
        System.out.println("Protected: " + protectedVar);
        System.out.println("Public: " + publicVar);
    }
}



