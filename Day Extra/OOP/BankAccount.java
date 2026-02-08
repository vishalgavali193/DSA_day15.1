public class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private int balance;
    BankAccount(int accountNumber , String accountHolderName, int balance){
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    public void deposit(int amount){
        balance+=amount;
        System.out.println("Amount deposited: " + amount);
    }
    public void withdraw(int amount){
        if(amount>balance){
            System.out.println("Insufficient balance");
        }else{
            balance-=amount;
            System.out.println("Amount withdrawn: " + amount);
        }
    }
    public static void bankName(){
        System.out.println("Bank name is SBI Bank");
    }   
    
    public void displayAccountDetails(){
        System.out.println("Account number is:" +accountNumber );
        System.out.println("Account holder name is:" +accountHolderName);
        System.out.println("Account balance is :" +balance);
    }




    //static method
    public static void workingHours(){
        System.out.println("Bank working hours are 9 AM to 5 PM");
        //displayAccountDetails(); //non-static method cannot be referenced from a static context
        bankName();
        //call static varible in static method
        //System.out.println(bankName); //static variable cannot be referenced from a static context
        //call non-static variable in static method
        //System.out.println(accountHolderName); //non-static variable cannot be referenced from a static context
    }




    //non-static method

    public void HolidayNotice(){
        System.out.println("Bank will remain closed on public holidays");
        workingHours();
        displayAccountDetails();
    }
    





    public static void main(String[] args) {
        BankAccount account = new BankAccount(1,"Vishal",1000);
        account.displayAccountDetails();
        account.deposit(500);
        account.displayAccountDetails();
        account.withdraw(2000);
        account.withdraw(300);
        account.displayAccountDetails();
        BankAccount.bankName();
        BankAccount.workingHours();
         BankAccount obj = new BankAccount(2,"Amit",2000);
         obj.HolidayNotice();
        
     }
}
