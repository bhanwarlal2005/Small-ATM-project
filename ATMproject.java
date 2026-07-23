import java.util.*;

public class ATMproject {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int balance = 10000;
        int choice;

        do {
            System.out.println("1. Check Balance ");
            System.out.println("2. Deposit Money ");
            System.out.println("3. Withdraw Money ");
            System.out.println("4. Exit Option ");

            System.out.println("enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance = " + balance);
                    break;

                case 2:
                    System.out.println("Enter Deposit amount: ");
                    int deposit = input.nextInt();

                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("Money Deposited Successfully");
                    } else {
                        System.out.println("Invalid Amount");
                    }
                    break;

                case 3:
                    System.out.println("Enter withdraw amount: ");
                    int withdraw = input.nextInt();

                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Please collect your Cash");
                    } else {
                        System.out.println("Invalid or Insufficient Balance");
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);
    }
}