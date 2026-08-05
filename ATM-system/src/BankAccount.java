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
public class BankAccount {
    //ozellikleri ekledim
    String ownerName;
    int accountNumber;
    double balance;

    // Bakiyeyi göster
    public void showBalance() {
        System.out.println("Current Balance: " + balance + " TL");
    }
    public BankAccount(String ownerName, int accountNumber, double balance) {
        this.ownerName = ownerName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    //para yatirma için
    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println(amount + " TL hesabiniza başariyla eklendi.");
    }

    // para cekme için
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(amount + " TL hesabinizdan başariyla çekildi");
        } else {
            System.out.println("Hesabınızda Yetersiz Bakiye var.");
        }
    }

    //bakiye göstertmek için method
    public void showAccountInfo() {
        System.out.println("======Account Informatıon======");
        System.out.println("Owner name  :" + ownerName);
        System.out.println("Account NO :" + accountNumber);
        System.out.println("Balance : " + balance + " TL");
        System.out.println("==========DEMAVRIN BANK=========");
    }
}
