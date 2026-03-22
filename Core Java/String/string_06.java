public class string_06 {
    
    public static void main(String[] args) {
        String str1 = "java";
        

    

        // 22. concat()
        System.out.println("22. concat(): " + str1.concat(" rocks"));
        // Output: java rocks




        // 23. toCharArray()
        String sample = "Java Programming";
        char[] chars = sample.toCharArray();

        System.out.print("23. toCharArray(): ");
        
        for (char c : chars) {
            System.out.print(c + " ");
        }
        System.out.println();
        // Output: J a v a   P r o g r a m m i n g 



        // 25. format()
        String formatted = String.format("25. format(): Name: %s, Age: %d", "Alice", 30);
        System.out.println(formatted);
        // Output: Name: Alice, Age: 30
    }
}


