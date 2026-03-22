class throw_02 {
    static void divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero not allowed");
        }

        else if (a == 0) {
            throw  new ArithmeticException("Balebale");
        }

        else{
            System.out.println("Result = " + (a / b));
        }
    }

    public static void main(String[] args) {
        divide(0, 0);
    }
}
