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

        Bank b = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        
       while(true){
            System.out.println("1.Display complete details");
            System.out.println("2.deposit amount");
            System.out.println("3.withdraw amount");
            System.out.println("check balance");
            System.out.println("5.Display account summary");
            System.out.println("6.check Minimum Balance");
            System.out.println("6.Exit");

            int choice = scanner.nextInt();

            switch(choice){
                case 1:
                    b.displayBankDetails();
                    b.displayUserDetils();
                    b.displayAccountDetails();
                    break;
                case 2:
                    System.out.println("enter the amount to be deposited");
                    double depositAmount = scanner.nextDouble();
                    b.deposit(depositAmount);
                    break;
                case 3:
                    System.out.println("enter the amount to be withdrawn");
                    double withdrawAmount = scanner.nextDouble();
                    b.withdraw(balance);
                    break;
                case 4:
                    System.out.println("Current Balance: " + balance);
                    break;
                case 5:
                    System.out.println(b.createAccountSummary());
                    break;
                case 6:
                    if (!b.hasMinimumBalance(1000)) {
                        System.out.println("Warning: Your balance is below the minimum required balance of 1000.");
                    } else {
                        System.out.println("Your balance meets the minimum requirement.");
                    }
                    break;
                case 7:
                    System.out.println("Exit");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");

            }
        }
    }
}