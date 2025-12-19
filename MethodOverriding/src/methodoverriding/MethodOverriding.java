class Bank{
    String getBankName(){
        return "Bank";}}

class SBI extends Bank {
    String getBankName(){
        return "SBI";}
}

class ICICI extends Bank {
    String getBankName() {
        return "ICICI";}}

class MethodOverriding{
    public static void main(String[] args){

        Bank b1 = new SBI();
        Bank b2 = new ICICI();

        System.out.println(b1.getBankName());
        System.out.println(b2.getBankName());}}
