// (in same package)

public class SamePackageTest {
    public static void main(String[] args) {
        AccessExample obj = new AccessExample();



        // System.out.println(obj.privateVar); ❌ Not accessible (private)
        System.out.println(obj.defaultVar);   // ✅ Accessible (same package)
        System.out.println(obj.protectedVar); // ✅ Accessible (same package)
        System.out.println(obj.publicVar);    // ✅ Accessible (public)
    }
}