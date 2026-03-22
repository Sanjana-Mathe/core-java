// recursion = function call itself


public class recur_01{

    static int num (int n) {

       if(n == 10) {
        return 10;         // base condition
       } 

       else {
            System.out.println(n);    // recursive condition
            return num(n+1);
       }

    }
    

    public static void main(String[] args) {
        
       int x = num(1);

       System.out.println(x);
    }
}