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

    void deposit(double depositAmount) {
        balance += depositAmount;
        System.out.println("Deposited: " + depositAmount);
        System.out.println("New Balance: " + balance);
    }


    double getBalance() {
        return balance;
    }

    void withdraw(double withdrawAmount) {
        if (withdrawAmount <= balance) {
            balance -= withdrawAmount;
            System.out.println("Withdrawn: " + withdrawAmount);
            System.out.println("New Balance: " + balance);
        } else {
            System.out.println("Insufficient balance. Withdrawal failed.");
        }
    }

    void displayCompleteDetails() {
        displayBankDetails();
        displayUserDetils();
        displayAccountDetails();
    }

    boolean matchesAccountNumber(long selectedAccountNumber) {
        return accountNumber == selectedAccountNumber;
    }
}