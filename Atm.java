import java.util.Scanner;

public class Atm{
private Account account;
Scanner sc = new Scanner(System.in);
public Atm(Account account){
    this.account = account;
}
    public void start(){
        System.out.print("Enter PIN:");
        int Entered_pin = sc.nextInt();
        if(login(Entered_pin)){
            while(running){
                showMenu();
                performOperation();
            }
        } else{
            System.out.println("INVALID PIN!");
        }
    }
    private boolean running =true;
    public boolean login(int enteredpin){
        if(account.checkPin(enteredpin)){
            return true;
        } else{
            return false;
        }
    }
    public void showMenu(){
        System.out.print("------ ATM MENU ------\n1. Check Balance\n2. Deposit\n3. Withdraw\n4. Change PIN\n5. Exit");
    }
    public void performOperation(){
        System.out.print("Enter your operation through numbers:");
        int enterednum = sc.nextInt();
        switch(enterednum){
            case 1:
                System.out.println("The balance is:" + account.checkBalance());
                break;
            case 2:
                System.out.print("Enter the amount:");
                int entermoney = sc.nextInt();
                account.depositMoney(entermoney);
                break;
            case 3:
                System.out.print("ENter the amount:");
                int Entermoney = sc.nextInt();
                account.withdrawMoney(Entermoney);
                break;
            case 4:
                System.out.print("Enter new pin:");
                int newPIN = sc.nextInt();
                account.changePin(newPIN);
                break;
            case 5:
                System.out.println("THANK YOU FOR USING MY ATM!");
                running =false;
                break;
            default:
                System.out.println("Invalid choice");
        }

    }
    
}