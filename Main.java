import java.util.Scanner;

// Custom exception for banking errors
class BankingException extends Exception {
    public BankingException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        boolean infiniteLoop = true;
        double[] accountBalance = new double[100];
        String[] accountName = new String[100];
        int size = 0; // Tracks number of accounts created

        Scanner sc = new Scanner(System.in);

        while (infiniteLoop) {
            System.out.println("\n===== Welcome to Akshat Bank Services =====");
            System.out.println("1 -> Add Customer");
            System.out.println("2 -> Change Customer Name");
            System.out.println("3 -> Check Account Balance");
            System.out.println("4 -> Deposit Money");
            System.out.println("5 -> Withdraw Money");
            System.out.println("6 -> Transfer Money");
            System.out.println("7 -> Summary of All Accounts");
            System.out.println("8 -> Quit");
            System.out.print("Enter your option: ");

            int option = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (option) {
                    case 1:
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Opening Balance Amount: ");
                        double amt = sc.nextDouble();
                        if (amt < 500) throw new BankingException("Opening balance must be at least 500 Rs.");

                        accountName[size] = name;
                        accountBalance[size] = amt;
                        size++;

                        System.out.println("Account created successfully!");
                        System.out.println("Account Number: " + (size - 1));
                        System.out.println("Account Holder: " + name);
                        System.out.println("Balance: " + amt + " Rs");
                        break;

                    case 2:
                        System.out.print("Enter your Account Number: ");
                        int accNum = sc.nextInt();
                        if (accNum >= size) throw new BankingException("Account does not exist!");

                        System.out.print("Enter the new Customer Name: ");
                        sc.nextLine();
                        String newName = sc.nextLine();
                        String oldName = accountName[accNum];
                        accountName[accNum] = newName;
                        System.out.println("Customer name updated from " + oldName + " to " + newName);
                        break;

                    case 3:
                        System.out.print("Enter your Account Number: ");
                        accNum = sc.nextInt();
                        if (accNum >= size) throw new BankingException("Account does not exist!");
                        System.out.println("Account Holder: " + accountName[accNum]);
                        System.out.println("Balance: " + accountBalance[accNum] + " Rs");
                        break;

                    case 4:
                        System.out.print("Enter your Account Number: ");
                        accNum = sc.nextInt();
                        if (accNum >= size) throw new BankingException("Account does not exist!");

                        System.out.print("Enter deposit amount: ");
                        amt = sc.nextDouble();
                        if (amt <= 0) throw new BankingException("Deposit amount must be positive!");

                        accountBalance[accNum] += amt;
                        System.out.println("Deposit successful! Updated Balance: " + accountBalance[accNum] + " Rs");
                        break;

                    case 5:
                        System.out.print("Enter your Account Number: ");
                        accNum = sc.nextInt();
                        if (accNum >= size) throw new BankingException("Account does not exist!");

                        System.out.print("Enter withdrawal amount: ");
                        amt = sc.nextDouble();
                        if (amt <= 0) throw new BankingException("Withdrawal amount must be positive!");
                        if (amt > accountBalance[accNum]) throw new BankingException("Insufficient balance!");

                        accountBalance[accNum] -= amt;
                        System.out.println("Withdrawal successful! Updated Balance: " + accountBalance[accNum] + " Rs");
                        break;

                    case 6:
                        System.out.print("Enter your Account Number: ");
                        int fromAcc = sc.nextInt();
                        if (fromAcc >= size) throw new BankingException("Sender account does not exist!");

                        System.out.print("Enter receiver Account Number: ");
                        int toAcc = sc.nextInt();
                        if (toAcc >= size) throw new BankingException("Receiver account does not exist!");

                        System.out.print("Enter amount to transfer: ");
                        amt = sc.nextDouble();
                        if (amt <= 0) throw new BankingException("Transfer amount must be positive!");
                        if (amt > accountBalance[fromAcc]) throw new BankingException("Insufficient balance!");

                        accountBalance[fromAcc] -= amt;
                        accountBalance[toAcc] += amt;
                        System.out.println("Transfer successful! " + amt + " Rs sent from " + accountName[fromAcc] + " to " + accountName[toAcc]);
                        break;

                    case 7:
                        System.out.println("\n===== All Accounts Summary =====");
                        for (int i = 0; i < size; i++) {
                            System.out.println("Acc No: " + i + " | Name: " + accountName[i] + " | Balance: " + accountBalance[i] + " Rs");
                        }
                        break;

                    case 8:
                        System.out.println("Thank you for using Akshat Bank Services!");
                        infiniteLoop = false;
                        break;

                    default:
                        throw new BankingException("Invalid option! Please select a valid menu option.");
                }
            } catch (BankingException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}
