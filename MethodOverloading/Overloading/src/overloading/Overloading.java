class Bank {

    String getBankName(int code) {
        return "SBI";
    }

    String getBankName(float code) {
        return "ICICI";
    }
}

public class Overloading{
    public static void main(String[] args) {

        Bank b = new Bank();

        System.out.println(b.getBankName(101));     
        System.out.println(b.getBankName(10.5f));   
    }
}
