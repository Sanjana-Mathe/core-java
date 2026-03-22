package test;
import demo.AccessExample;

public class NonSubClassInDifferentPackage {
    public static void main(String[] args) {
        AccessExample obj = new AccessExample();

        // System.out.println(obj.privateVar); ❌ private
        // System.out.println(obj.defaultVar); ❌ default
        // System.out.println(obj.protectedVar); ❌ protected (not subclass)
        System.out.println(obj.publicVar);    // ✅ public
    }
}
