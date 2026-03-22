interface Payment {
    void pay();
}

class UPI implements Payment {
    public void pay() {
        System.out.println("Payment using UPI");
    }
}

class Card implements Payment {
    public void pay() {
        System.out.println("Payment using Card");
    }
}

public class poly_04{
    public static void main(String[] args) {
        Payment p;

        p = new UPI();
        p.pay();

        p = new Card();
        p.pay();
    }
}
