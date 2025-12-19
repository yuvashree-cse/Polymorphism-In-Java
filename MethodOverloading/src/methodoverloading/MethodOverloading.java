class Bank{

    String getBankName(){
        return "SBI";}

    String getBankName1(){
        return "ICICI";}}

public class MethodOverloading{
    public static void main(String[] args){

        Bank b = new Bank();

        System.out.println(b.getBankName());
        System.out.println(b.getBankName1());
    }
}