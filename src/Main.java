import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {

    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static MyStack transactionHistory = new MyStack();
    static Queue<BankAccount> accountRequests = new LinkedList<>();
    static BankAccount[] accountArray = new BankAccount[3];

    static int nextAccountNumber = 4;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        fillArrayAccounts();
        addArrayAccountsToLinkedList();

        boolean exit = false;

        while (!exit) {
            System.out.println("\nMINI BANKING SYSTEM");
            System.out.println("1 - Enter Bank");
            System.out.println("2 - Enter ATM");
            System.out.println("3 - Admin Area");
            System.out.println("4 - Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);

            if (choice == 1) {
                bankMenu(sc);
            } else if (choice == 2) {
                atmMenu(sc);
            } else if (choice == 3) {
                adminMenu(sc);
            } else if (choice == 4) {
                exit = true;
                System.out.println("Program finished.");
            } else {
                System.out.println("Wrong choice, try again.");
            }
        }

        sc.close();
    }

    public static void fillArrayAccounts() {
        accountArray[0] = new BankAccount("1", "Ayim", 150000);
        accountArray[1] = new BankAccount("2", "Nail", 220000);
        accountArray[2] = new BankAccount("3", "Sungat", 300000);
    }

    public static void addArrayAccountsToLinkedList() {
        for (int i = 0; i < accountArray.length; i++) {
            accounts.add(accountArray[i]);
        }
    }

    public static void bankMenu(Scanner sc) {
        boolean back = false;

        while (!back) {
            System.out.println("\nBANK MENU");
            System.out.println("1 - Submit account request");
            System.out.println("2 - Display all accounts");
            System.out.println("3 - Search account");
            System.out.println("4 - Deposit");
            System.out.println("5 - Withdraw");
            System.out.println("6 - Transaction history");
            System.out.println("7 - Back");
            System.out.print("Choose: ");

            int choice = readInt(sc);

            if (choice == 1) {
                submitAccountRequest(sc);
            } else if (choice == 2) {
                displayAllAccounts();
            } else if (choice == 3) {
                searchAccountByUsername(sc);
            } else if (choice == 4) {
                depositMoney(sc);
            } else if (choice == 5) {
                withdrawMoney(sc);
            } else if (choice == 6) {
                transactionMenu(sc);
            } else if (choice == 7) {
                back = true;
            } else {
                System.out.println("Wrong choice, try again.");
            }
        }
    }

    public static void transactionMenu(Scanner sc) {
        boolean back = false;

        while (!back) {
            System.out.println("\nTRANSACTION MENU");
            System.out.println("1 - Show all history");
            System.out.println("2 - Show last transaction");
            System.out.println("3 - Undo last transaction");
            System.out.println("4 - Back");
            System.out.print("Choose: ");

            int choice = readInt(sc);

            if (choice == 1) {
                showTransactionHistory();
            } else if (choice == 2) {
                showLastTransaction();
            } else if (choice == 3) {
                undoLastTransaction();
            } else if (choice == 4) {
                back = true;
            } else {
                System.out.println("Wrong choice, try again.");
            }
        }
    }

    public static void atmMenu(Scanner sc) {
        boolean back = false;

        while (!back) {
            System.out.println("\nATM MENU");
            System.out.println("1 - Balance enquiry");
            System.out.println("2 - Withdraw");
            System.out.println("3 - Back");
            System.out.print("Choose: ");

            int choice = readInt(sc);

            if (choice == 1) {
                balanceEnquiry(sc);
            } else if (choice == 2) {
                withdrawMoney(sc);
            } else if (choice == 3) {
                back = true;
            } else {
                System.out.println("Wrong choice, try again.");
            }
        }
    }

    public static void adminMenu(Scanner sc) {
        boolean back = false;

        while (!back) {
            System.out.println("\nADMIN MENU");
            System.out.println("1 - View pending account requests");
            System.out.println("2 - Process next account request");
            System.out.println("3 - Back");
            System.out.print("Choose: ");

            int choice = readInt(sc);

            if (choice == 1) {
                showPendingRequests();
            } else if (choice == 2) {
                processNextAccountRequest();
            } else if (choice == 3) {
                back = true;
            } else {
                System.out.println("Wrong choice, try again.");
            }
        }
    }

    public static void displayAllAccounts() {
        System.out.println("\nACCOUNTS LIST");

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        for (int i = 0; i < accounts.size(); i++) {
            System.out.println((i + 1) + ". " + accounts.get(i));
        }
    }

    public static void searchAccountByUsername(Scanner sc) {
        System.out.print("Enter username to search: ");
        String username = sc.next();

        BankAccount found = findAccount(username);

        if (found != null) {
            System.out.println("Account found:");
            System.out.println(found);
        } else {
            System.out.println("Account not found.");
        }
    }

    public static void depositMoney(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.next();

        BankAccount found = findAccount(username);

        if (found == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter deposit amount: ");
        double amount = readDouble(sc);

        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        found.balance += amount;
        transactionHistory.push("Deposit " + amount + " to " + found.username);

        System.out.println("New balance: " + found.balance);
    }

    public static void withdrawMoney(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.next();

        BankAccount found = findAccount(username);

        if (found == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter withdraw amount: ");
        double amount = readDouble(sc);

        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        if (found.balance >= amount) {
            found.balance -= amount;
            transactionHistory.push("Withdraw " + amount + " from " + found.username);
            System.out.println("New balance: " + found.balance);
        } else {
            System.out.println("Not enough balance.");
        }
    }

    public static void showTransactionHistory() {
        transactionHistory.display();
    }

    public static void showLastTransaction() {
        String last = transactionHistory.peek();

        if (last == null) {
            System.out.println("No transactions.");
        } else {
            System.out.println("Last transaction: " + last);
        }
    }

    public static void undoLastTransaction() {
        String removed = transactionHistory.pop();

        if (removed == null) {
            System.out.println("No transaction to undo.");
        } else {
            System.out.println("Undo -> " + removed + " removed");
        }
    }

    public static void submitAccountRequest(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.next();

        String accountNumber = String.valueOf(nextAccountNumber);
        nextAccountNumber++;

        BankAccount request = new BankAccount(accountNumber, username, 0);
        accountRequests.add(request);

        System.out.println("Request added.");
    }

    public static void showPendingRequests() {
        System.out.println("\nPENDING ACCOUNT REQUESTS");

        if (accountRequests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        for (BankAccount acc : accountRequests) {
            System.out.println(acc);
        }
    }

    public static void processNextAccountRequest() {
        if (accountRequests.isEmpty()) {
            System.out.println("No requests.");
            return;
        }

        BankAccount acc = accountRequests.poll();
        accounts.add(acc);

        System.out.println("Account created: " + acc.username);
    }

    public static void balanceEnquiry(Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.next();

        BankAccount acc = findAccount(username);

        if (acc == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println("Balance: " + acc.balance);
        }
    }

    public static BankAccount findAccount(String username) {
        for (BankAccount acc : accounts) {
            if (acc.username.equalsIgnoreCase(username)) {
                return acc;
            }
        }
        return null;
    }

    public static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Enter number!");
            sc.next();
        }
        return sc.nextInt();
    }

    public static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.println("Enter number!");
            sc.next();
        }
        return sc.nextDouble();
    }
}