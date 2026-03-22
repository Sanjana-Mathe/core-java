/* String Builder */

public class string_02 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" World");
        System.out.println(sb);  // Hello World

        sb.insert(5, ",");
        System.out.println(sb);  // Hello, World

        sb.replace(6, 11, "Java");
        System.out.println(sb);  // Hello, Java

        sb.delete(5, 6);
        System.out.println(sb);  // Hello Java

        sb.reverse();
        System.out.println(sb);  // avaJ olleH


        /* 
        StringBuilder sb = new StringBuilder("Java");
        System.out.println(sb.length());    // 4
        System.out.println(sb.capacity());  // 16 (default) + 4 = 20
        */
        
    }
}


