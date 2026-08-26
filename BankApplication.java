import java.util.Scanner;
public class BankApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       String bankName;
       int userId;
       String userName;
       long accountNumber;
       String accountType;
       double balance;
        int numberOfAccounts;

        System.out.print("Enter Number of Accounts: ");
        numberOfAccounts = scanner.nextInt();
        scanner.nextLine();

        Bank[] bankAccounts = new Bank[numberOfAccounts];

        for(int i=0;i<numberOfAccounts;i++){
             System.out.print("Enter Bank Name: ");
        bankName = scanner.nextLine();

        System.out.print("Enter User ID: ");
        userId = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Enter User Name: ");
        userName = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        accountNumber = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Enter Account Type: ");
        accountType = scanner.nextLine();

        System.out.print("Enter Current Balance: ");
        balance = scanner.nextDouble();
        scanner.nextLine();

        bankAccounts[i] = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        }
        int choice;
        do {
            System.out.println("\nBank Application Menu:");
            System.out.println("1. Display All Account details");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Check Balance");
            System.out.println("5. Create Account Summary");
            System.out.println("6. Check Minimum Balance Requirement");
            System.out.println("7. Exit");
            System.out.println("8. Exit Application");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            if (choice == 1) {
                for (int i = 0; i < numberOfAccounts; i++) {
                    bankAccounts[i].displayCompleteDetails();
                }
                continue;
            }

            if (choice >= 2 && choice <= 6) {
                System.out.print("Enter the account number to perform operations: ");
                long selectedAccountNumber = scanner.nextLong();
                Bank selectedAccount = null;

                for (int i = 0; i < numberOfAccounts; i++) {
                    if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                        selectedAccount = bankAccounts[i];
                        break;
                    }
                }

                if (selectedAccount == null) {
                    System.out.println("Account not found.");
                    continue;
                }

                switch (choice) {
                    case 2:
                        System.out.println("enter the amount to be deposited");
                        double depositAmount = scanner.nextDouble();
                        selectedAccount.deposit(depositAmount);
                        break;
                    case 3:
                        System.out.println("enter the amount to be withdrawn");
                        double withdrawAmount = scanner.nextDouble();
                        selectedAccount.withdraw(withdrawAmount);
                        break;
                    case 4:
                        System.out.println("Current Balance: " + selectedAccount.getBalance());
                        break;
                    case 5:
                        System.out.println(selectedAccount.createAccountSummary());
                        break;
                    case 6:
                        if (!selectedAccount.hasMinimumBalance(1000)) {
                            System.out.println("Warning: Your balance is below the minimum required balance of 1000.");
                        } else {
                            System.out.println("Your balance meets the minimum requirement.");
                        }
                        break;
                    default:
                        break;
                }
            } else if (choice == 7) {
                System.out.println("Exit");
            } else if (choice != 8) {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 7 && choice != 8);

        if (choice == 8) {
            System.out.println("Thank you for using the Bank Application.");
        }
        scanner.close();
    }
}