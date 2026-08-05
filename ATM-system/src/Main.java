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
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount("Devran", 12345, 5000);
        ATM atm = new ATM();
        int choice;
        do {
            atm.showMenu();
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    account.showAccountInfo();
                    break;
                    case 2:
                        atm.depositMoney(account);
                        break;
                        case 3:
                            atm.withdrawMoney(account);
                            break;
                            case 4:
                                account.showBalance();
                                break;
                case 0:
                                    System.out.println("Thanks for using demavrin atm systems :)");
                                    break;
                default:
                                        System.out.println("Invalid choice");
            }

        } while (choice!=0);
        scanner.close();
    }
}
