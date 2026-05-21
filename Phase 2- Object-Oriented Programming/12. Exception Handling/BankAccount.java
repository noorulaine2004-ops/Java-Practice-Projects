import java.util.*;

public class BankAccount {
    private String owner;  
    private double balance;
    private String accountNumber;
    private boolean isFrozen=false;
 
    public BankAccount(String owner, String accountNumber,double balance) {
        this.owner         = owner;
        this.accountNumber = accountNumber;
        this.balance       = balance;
    }

static class InsufficientFundsException extends RuntimeException{
    public InsufficientFundsException(double request, double available) {
        super("Insufficient funds. Attempted to withdraw " + request + ", but balance is " + available);
    }
}
static class InvalidAmountException extends RuntimeException{
    public InvalidAmountException(double amount) {
        super("Invalid amount. Amount must be positive.");
    }
}
static class AccountFrozenException extends RuntimeException{
    public AccountFrozenException(String accountNumber) {
        super("Account " + accountNumber + " is frozen.");
    }
}

    public void freezeAccount() {
        isFrozen = true;
        System.out.println("Account " + accountNumber + " is now frozen.");
    }
    public void unfreezeAccount() {
        isFrozen = false;
        System.out.println("Account " + accountNumber + " is now unfrozen.");
    }    
    public void deposit(double amount) {
        if (isFrozen)       
            throw new AccountFrozenException(accountNumber);
        if (amount <= 0) throw new InvalidAmountException(amount);
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
    } 
    public void withdraw(double amount) {
        if (isFrozen)       
            throw new AccountFrozenException(accountNumber);
        if (amount <= 0)      
            throw new InvalidAmountException(amount);
        if (amount > balance) 
            throw new InsufficientFundsException(amount, balance);
        balance -= amount;
        System.out.println("Withdrew " + amount + ". New balance: " + balance);
    }
    public void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Owner: " + owner);
        System.out.println("Balance: " + balance);
        System.out.println("Status: " + (isFrozen ? "Frozen" : "Active"));
    }
    public double getBalance() {
        return balance;
    }

    public static void printMenu(){
        System.out.printf("%20s BANK MENU\n","");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Unfreeze Account");
            System.out.println("4. Freeze Account");
            System.out.println("5. Display Account Information");
            System.out.println("6. Display Bank Menu");
            System.out.println("7. Exit");
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the number of bank accounts: ");
        int n=sc.nextInt();
        sc.nextLine();

        BankAccount[] account=new BankAccount[n];
        for(int i=0;i<n;i++){

            System.out.printf("\nEnter the details for account " + (i+1) + ": \n","");
            System.out.println("Owner name: ");
            String owner=sc.nextLine();
            System.out.println("Acccount number: ");
            String accountNumber=sc.nextLine();
            System.out.println("Initial balance: ");
            double balance=sc.nextDouble();
            sc.nextLine();

            account[i]=new BankAccount(owner, accountNumber, balance);
        }        
        printMenu();
        int ch;
        while(true){

            System.out.println("Enter your choice: ");
            ch=sc.nextInt();
            sc.nextLine();

            if(ch==7){
                System.out.println("Exiting...");
                break;
            }
            if(ch < 1 || ch > 7){
            System.out.println("Invalid choice. Please enter a number between 1 and 7.");
            continue;
            }
            System.out.println("Enter the account number: ");
            String accNum=sc.nextLine();
            BankAccount selectedAccount=null;
            for(BankAccount acc:account){
                if(acc.accountNumber.equals(accNum)){
                    selectedAccount=acc;
                    break;
                }
            }
            if(selectedAccount==null){
                System.out.println("Account not found. Please try again.");
                continue;
            }
            try{
             switch(ch){
                case 1:
                    System.out.println("Enter the amount to deposit: ");
                    double depAmount=sc.nextDouble();
                    sc.nextLine();
                    selectedAccount.deposit(depAmount);
                    break;
                case 2:
                    System.out.println("Enter the amount to withdraw: ");
                    double withAmount=sc.nextDouble();
                    sc.nextLine();
                    selectedAccount.withdraw(withAmount);
                    break;
                case 3:
                    selectedAccount.unfreezeAccount();
                    break;
                case 4:
                    selectedAccount.freezeAccount();
                    break;
                case 5:
                    selectedAccount.displayAccount();
                    break;
                case 6:
                    printMenu();
            
        }
    }catch(RuntimeException e){
        System.out.println(e.getMessage());
    }
} 
sc.close();
    }
}