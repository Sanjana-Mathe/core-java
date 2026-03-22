class throw_04 {
    static void printLength(String str) {
        if (str == null) {
            throw new NullPointerException("String is null");
        }
        System.out.println("Length = " + str.length());
    }

    public static void main(String[] args) {
        printLength(null);
    }
}
