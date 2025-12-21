class Bank {

    String getBankName(int code) {
        return "SBI";
    }
}

class ICICIBank extends Bank {

    @Override
    String getBankName(int code) {
        return "ICICI";
    }
}

public class Overriding{
    public static void main(String[] args) {

        Bank b1 = new Bank();
        Bank b2 = new ICICIBank();

        System.out.println(b1.getBankName(1));
        System.out.println(b2.getBankName(1));
    }
}
