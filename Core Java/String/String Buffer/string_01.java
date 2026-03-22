/*  StringBuffer */

public class string_01 {
    public static void main(String[] args) {
        // StringBuffer sb = new StringBuffer("Hello");

        
        // sb.append(" World");
        // System.out.println(sb);  // Output: Hello World

        // sb.insert(5, ",");
        // System.out.println(sb);  // Output: Hello, World

        // sb.replace(2, 6, "Java");
        // System.out.println(sb);  // Output: Hello, Java

        // sb.delete(2, 5);
        // System.out.println(sb);  // Output: Hello Java

        // sb.reverse();
        // System.out.println(sb);  // Output: avaJ olleH
       

         
            StringBuffer sb = new StringBuffer("Java ");
            System.out.println(sb.capacity()); // Default 16 + "Java".length() = 21
            System.out.println(sb.length());   // 4

        
    }
}
