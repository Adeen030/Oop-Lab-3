import java.util.Scanner;
class Account{
    Scanner sc = new Scanner(System.in);
    private int balance;

    public Account(Account other,String name) {
        System.out.println("Account created for " + name);
        this.balance = other.getBalance();
    }

    
    public Account(String name) {
        System.out.println("Account created For : " + name);

    }


    void setBalance(int b){
        this.balance = b;
    }

    int getBalance(){
        return this.balance;
    }

    void depositAmount(int m){
        this.balance = this.balance + m;
        System.out.println("Amount depositted succesfully");
    }

    void withDrawAmount(){
        System.out.println("Enter the amount you want to withdraw : ");
        int m = sc.nextInt();
        if(m < this.balance){
        this.balance = this.balance - m;
        System.out.println("Amount withdrawn successfully");
        }
        else{
            System.out.println("This amount cannot be withdrawn due to insufficient balance");
        }
    }

    void showBalance(){
        System.out.println("Current Balance is : " + this.balance);
    }
}




public class GradedTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter the name for the first account ");
        String name = sc.next();

        Account a1 = new Account(name);
        System.out.println("Enter the balance : ");
        int b = sc.nextInt();
        a1.setBalance(b);
        System.out.println("The balance is : " + a1.getBalance());

        a1.withDrawAmount();

        System.out.println("Enter the amount you want to deposit : ");
        int m = sc.nextInt();
        a1.depositAmount(m);

        a1.showBalance();

        System.out.println("Enter the name for the second account : ");
        name = sc.next();
        Account a2 = new Account(a1,name);
        System.out.println("The balance for the second account is : ");
        a2.showBalance();
         
        a2.withDrawAmount();

        System.out.println("Enter the amount you want to deposit : ");
        m = sc.nextInt();
        a2.depositAmount(m);

        System.out.println("After withdrawing and depositing amounts from second account ");
        a2.showBalance();

    }
}
