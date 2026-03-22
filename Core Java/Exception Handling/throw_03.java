class throw_03 {
    static void checkPassword(String pwd) {
        if (pwd.length() < 6) {
            throw new RuntimeException("Password too short");
        }
        System.out.println("Password accepted");
    }

    public static void main(String[] args) {
        checkPassword("abc");
    }
}
