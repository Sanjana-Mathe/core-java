public class recur_02 {
    static int num(int n){
        if(n==0)
        {
            return 0;
        }

        else 
        {
            System.out.println(" "+n);
            return num(n-1);
        }
    }


    public static void main(String[] args) {
        int z = num(10);

        System.out.println(" "+z);
    }
}


/*
1. print only even numbers 1 - n in recursoin

2. print table in recursion

3. print all numbers in ascending order and if n = 1 print "start" or  n = 5 "middle" or n = 10 "Stop"

start 
2
3
4
middle

*/