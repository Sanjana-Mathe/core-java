public class string_02 {
    
    public static void main(String[] args) {
    
        String sample = "Java Program";

        // 1. length()
        System.out.println("1. length(): " + sample.length());  

        // 2. charAt(int index)
        System.out.println("2. charAt(2): " + sample.charAt(2)); // Output: v

        // 3. toUpperCase()
        System.out.println("3. toUpperCase(): " + sample.toUpperCase()); // Output: JAVA PROGRAMMING

        // 4. toLowerCase()
        System.out.println("4. toLowerCase(): " + sample.toLowerCase()); // Output: java programming

        // 5. trim()
        String original = "  Hello Java  ";
        
        System.out.println("5. trim(): '" + original.trim() + "'"); // Output: 'Hello Java'
    }
}


