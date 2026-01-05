class BankAccount {
    String accountNumber;
    String holderName;
    double balance;
   
    public BankAccount(){
        this.accountNumber = "000000";
        this.holderName = "Default Name";
        this.balance = 0.0; 
    }

    public BankAccount(String accountNumber, String name, double initialBalance){
        this.accountNumber =accountNumber;
        this.holderName = name;
        this.balance = initialBalance;
    }

    public void deposit(double amount){
        this.balance = this.balance + amount;
        System.out.println("Deposited: " + amount);
    }
    
public void withdraw(double amount){
    if(amount <= this.balance){
        this.balance = this.balance - amount ;
        System.out.println("Withdrawn: " + amount);
    } else{
        System.out.println("Insufficient funds!");
    }
    }

    public void display(){
        System.out.println("Account Number: " + this.accountNumber);
        System.out.println("Holder Name: " + this.holderName);
        System.out.println("Balance: " + this.balance);
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount();
        account1.display();
        account1.deposit(500);
        account1.withdraw(200);
        account1.display();

        BankAccount account2 = new BankAccount("123456", "Alice", 1000);
        account2.display();
        account2.deposit(300);
        account2.withdraw(1500); // Should show insufficient funds
        account2.display();
    }

}