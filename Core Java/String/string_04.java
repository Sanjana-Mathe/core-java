public class string_04 {
   
    public static void main(String[] args) {
        String sample = "Java Programming";

        // 11. indexOf()
        System.out.println("11. indexOf('a'): " + sample.indexOf('a'));
        // Output: 1 (first occurrence of 'a')

        // 12. lastIndexOf()
        System.out.println("12. lastIndexOf('a'): " + sample.lastIndexOf('a'));
        // Output: 13 (last occurrence of 'a')

        // 13. substring(int beginIndex)
        System.out.println("13. substring(5): " + sample.substring(5));
        // Output: Programming



        // 14. substring(int, int)
        System.out.println("14. substring(5, 8): " + sample.substring(5, 8));
        // Output: Pro

        
        // 15. replace(char, char)
        System.out.println("15. replace('a', '@'): " + sample.replace('a', '@'));
        // Output: J@v@ Progr@mming
    }
}


