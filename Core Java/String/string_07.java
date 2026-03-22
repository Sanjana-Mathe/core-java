public class string_07 {
    
    public static void main(String[] args) {
        // 26. join()
        String joined = String.join("-", "2025", "09", "26");
        System.out.println("26. join(): " + joined);
        // Output: 2025-09-26



        
        // 27. intern()
        String s1 = new String("Java").intern();
        String s2 = "Java";
        System.out.println("27. intern(): " + (s1 == s2));
        // Output: true (both refer to same string in string pool)
    }
}


