class  Bank {
    public String accountname = "Datta Sir";

    private int pin = 1010;


    public int getpin(){
        return pin;
    }

    public void setpin(int p){
        pin = p;
    }

    
}


public class encap_03 {
    public static void main(String[] args) {
        Bank d = new Bank();

        System.out.println(d.accountname);

        System.out.println(d.getpin());

        d.setpin(1000);
        System.out.println(d.getpin());
    }
}
