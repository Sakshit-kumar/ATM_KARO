public class Main{
    public static void main(String[] args){
        Account account = new Account("Sakshit", 12345, 11111, 999999);
        Atm atm = new Atm(account);
        atm.start();
    }
}