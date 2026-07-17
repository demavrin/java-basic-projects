/*
*  ██████╗ ███████╗██╗   ██╗██████╗  █████╗ ███╗   ██╗
*  ██╔══██╗██╔════╝██║   ██║██╔══██╗██╔══██╗████╗  ██║
*  ██║  ██║█████╗  ██║   ██║██████╔╝███████║██╔██╗ ██║
*  ██║  ██║██╔══╝  ╚██╗ ██╔╝██╔══██╗██╔══██║██║╚██╗██║
*  ██████╔╝███████╗ ╚████╔╝ ██║  ██║██║  ██║██║ ╚████║
*  ╚═════╝ ╚══════╝  ╚═══╝  ╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═══╝
*
*  Devran Türköz
*  Software Engineering Student
*  Nişantaşı University
*/
import java.util.Scanner;

public class ATM {

    Scanner scanner = new Scanner(System.in);

    public void showMenu() {

        System.out.println("\n===== Welcome to Demavrin ATM SYSTEM =====");
        System.out.println("1. Show Account Information");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Show Balance");
        System.out.println("0. Exit");
        System.out.print("Please choose an option: ");
    }

    public void depositMoney(BankAccount account) {

        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();

        account.deposit(amount);
    }

    public void withdrawMoney(BankAccount account) {

        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        account.withdraw(amount);
    }
}
