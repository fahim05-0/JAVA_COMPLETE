package IITLaB;


import java.util.Scanner;

public class BankManagementTerminal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENter Account Details\n");
        System.out.print("Account Number: ");
        String n1 = sc.nextLine();
        System.out.print("Name: ");
        String h1 = sc.nextLine();
        System.out.print("Gender: ");
        String g1 = sc.nextLine();
        System.out.print("Initial Deposit: ");
        double d1 = sc.nextDouble();

        BankAccount a1 = new BankAccount(n1, h1, g1, d1);

        System.out.print("Deposit amount: ");
        a1.deposit(sc.nextDouble());
        System.out.print("Withdraw amount: ");
        a1.withdraw(sc.nextDouble());
        sc.nextLine();

        System.out.println("Enter Acoount Details\n");
        System.out.print("Account Number: ");
        String n2 = sc.nextLine();
        System.out.print("Name: ");
        String h2 = sc.nextLine();
        System.out.print("Gender: ");
        String g2 = sc.nextLine();
        System.out.print("Initial Deposit: ");
        double d2 = sc.nextDouble();

        BankAccount a2 = new BankAccount(n2, h2, g2, d2);

        System.out.print("Transfer amount : ");
        a1.transferFund(a2, sc.nextDouble());

        System.out.println("\n" + a1.getSummary());
        System.out.println("Current Balance: $" + a1.getBalance());
        System.out.println("\n" + a2.getSummary());
        System.out.println("Current Balance: $" + a2.getBalance());

        sc.close();
    }
}