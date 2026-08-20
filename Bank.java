public class Bank {
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }

    void displayUserDetils(){
        System.out.println("User ID: "+userId);
        System.out.println("User Name: "+userName);
    }

    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("current balance: " + balance);
    }

    String createAccountSummary() {
        String summary ="Bank Name: "+ bankName +
               "\nUser Name: "+ userName +
               "\nAccount Number: " + accountNumber +
               "\nAccount Type: " + accountType +
               "\nCurrent Balance: " + balance;
        return summary;
    }

    boolean hasMinimumBalance(double minimumBalance) {
        return balance >= minimumBalance;
    }

    boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. New balance: " + balance);
            return true;
        } else {
            System.out.println("Deposit amount must be positive.");
            return false;
        }
    }
    boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance){
            balance = balance - amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
            return true;
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance.");
            return false;
        }
    }

    double checkBalance(){
        return balance;


       
    }
}