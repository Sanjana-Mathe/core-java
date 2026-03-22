/*   throws Without try-catch (JVM Handles)    */

public class throws_02 {

    static void divide() throws Exception {
        int a = 10 / 0;
        System.out.println(a);
    }

    public static void main(String[] args) throws Exception {
        divide();
    }
}
