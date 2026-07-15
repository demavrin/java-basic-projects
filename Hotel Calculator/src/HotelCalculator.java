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
 *  GitHub: github.com/demavrin
 */

import java.util.Scanner;

public class HotelCalculator {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        menu();

        int choice = input.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Kaç gün konaklama olacak: ");
                int days = input.nextInt();

                System.out.print("Günlük ücret: ");
                double dailyPrice = input.nextDouble();

                double total = roomPrice(days, dailyPrice);

                System.out.println("Toplam Oda Ücreti: " + total + " TL");
                break;

            case 2:
                System.out.print("Toplam fiyatı giriniz: ");
                double price = input.nextDouble();

                double vatTotal = calculateVat(price);

                System.out.println("KDV Dahil Toplam: " + vatTotal + " TL");
                break;

            case 3:
                System.out.print("Toplam fiyatı giriniz: ");
                double totalPrice = input.nextDouble();

                System.out.print("İndirim yüzdesi: ");
                double percent = input.nextDouble();

                double discountedPrice = discount(totalPrice, percent);

                System.out.println("İndirimli Fiyat: " + discountedPrice + " TL");
                break;

            case 4:
                totalPayment();
                break;

            case 5:
                System.out.println("Programdan çıkılıyor...");
                break;

            default:
                System.out.println("Geçersiz seçim!");
        }

    }

    public static void menu() {
        System.out.println("===== HOTEL CALCULATOR =====");
        System.out.println("1 - Oda Ücreti Hesapla");
        System.out.println("2 - KDV Hesapla");
        System.out.println("3 - İndirim Hesapla");
        System.out.println("4 - Toplam Ödeme");
        System.out.println("5 - Çıkış");
        System.out.print("Seçiminiz: ");
    }

    public static double roomPrice(int days, double dailyPrice) {
        double price = days * dailyPrice;
        return price;
    }

    public static double calculateVat(double price) {
        double vatRate = 0.10;
        double vatPrice = price + (price * vatRate);
        return vatPrice;
    }

    public static double discount(double price, double percent) {
        double discountAmount = price * (percent / 100);
        double finalPrice = price - discountAmount;
        return finalPrice;
    }

    public static void totalPayment() {

        System.out.print("Kaç gün konaklama olacak: ");
        int days = input.nextInt();

        System.out.print("Günlük ücret: ");
        double dailyPrice = input.nextDouble();

        System.out.print("İndirim yüzdesi: ");
        double percent = input.nextDouble();

        double room = roomPrice(days, dailyPrice);
        double vat = calculateVat(room);
        double finalPrice = discount(vat, percent);

        System.out.println("----------------------------");
        System.out.println("Oda Ücreti      : " + room + " TL");
        System.out.println("KDV Dahil       : " + vat + " TL");
        System.out.println("İndirim Sonrası : " + finalPrice + " TL");
    }
}