public class string_03 {
    
    public static void main(String[] args) {
        String str1 = "java";
        String str2 = "JAVA";

        // 6. equals()
        System.out.println("6. equals(): " + str1.equals(str2)); 
        // Output: false (case-sensitive comparison)

        // 7. equalsIgnoreCase()
        System.out.println("7. equalsIgnoreCase(): " + str1.equalsIgnoreCase(str2)); 
        // Output: true (case-insensitive comparison)

        
        String sample = "Java Programming";

        // 8. contains()
        System.out.println("8. contains('Java'): " + sample.contains("Java")); 
        // Output: true

        // 9. startsWith()
        System.out.println("9. startsWith('Java'): " + sample.startsWith("Java")); 
        // Output: true

        // 10. endsWith()
        System.out.println("10. endsWith('ing'): " + sample.endsWith("irng")); 
        // Output: true
    }
}


