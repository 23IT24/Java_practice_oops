import java.util.Scanner;

class AtmMethods {
    String name;
    int accountNumber;
    int balance;

    void customerDetails(String name, int accNo, int bal) {
        this.name = name;
        this.accountNumber = accNo;
        this.balance = bal;
    }

    void deposit(int amount) {
        balance += amount;
        System.out.println("Amount Deposited: " + amount);
        System.out.println("Current Balance: " + balance);
    }

    void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
            System.out.println("Current Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

public class Atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AtmMethods atm = new AtmMethods();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        int bal = sc.nextInt();

        atm.customerDetails(name, accNo, bal);

        int choice;

        do{
         
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Deposit Amount: ");
                    int depositAmount = sc.nextInt();
                    atm.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter Withdraw Amount: ");
                    int withdrawAmount = sc.nextInt();
                    atm.withdraw(withdrawAmount);
                    break;

                case 3:
                    atm.checkBalance();
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }while(choice!=4);

     

        sc.close();
    }
}
