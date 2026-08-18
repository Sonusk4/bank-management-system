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
        b.displayBankDetails();
        b.displayUserDetils();
        b.displayAccountDetails();
        System.out.println("\nAccount Summary:");
        System.out.println(b.createAccountSummary());

        if (!b.hasMinimumBalance(1000)) {
            System.out.println("Warning: Your balance is below the minimum required balance of 1000.");
        } else {
            System.out.println("Your balance meets the minimum requirement.");
        }
        scanner.close();

    }
}