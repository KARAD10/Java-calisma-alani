// Eğer girilen tutar 0 ve 1000 arasında ise KDV oranı %18, 1000 ve üzeri ise KDV oranı %8 olarak hesaplanacaktır. Ternary operatörünü kullanınız.

public class TernaryKDV {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Lütfen tutarı giriniz: ");
        double tutar = scanner.nextDouble();

        double kdvOrani = (tutar >= 0 && tutar < 1000) ? 0.18 : (tutar >= 1000) ? 0.08 : -1;

        if (kdvOrani == -1) {
            System.out.println("Geçersiz tutar girdiniz. Lütfen 0 ve üzeri bir değer giriniz.");
        } else {
            double kdvTutari = tutar * kdvOrani;
            double toplamTutar = tutar + kdvTutari;
            System.out.println("KDV Tutarı: " + kdvTutari);
            System.out.println("Toplam Tutar: " + toplamTutar);
        }
    }
}
