import java.util.Scanner;

public class Bankapp {

    public static void main(String[] args) {

        Bankservice service = new Bankservice();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Banking Transaction System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();
                    service.createAccount(accNo, name, bal);
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    service.deposit(sc.nextInt(), sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    service.withdraw(sc.nextInt(), sc.nextDouble());
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    service.viewAccount(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
