public class string_05 {
    
    public static void main(String[] args) {
        String sample = "Java Programming";
        String empty = "";
        String str1 = "java";


        // 17. split()
        String[] words = sample.split(" ");
        System.out.print("17. split(): ");

        // for each loop
        for (String w : words) {
            System.out.print(w + " | ");
        }
        System.out.println(); 
        // Output: Java | Programming |


        // 18. isEmpty()
        System.out.println("18. isEmpty(): " + str1.isEmpty());
        // Output: true


        
        // 20. compareTo()
        System.out.println("20. compareTo('java'): " + str1.compareTo("java"));
        // Output: 0 (equal strings lexicographically)
    }
}

