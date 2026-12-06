// Tanımlanan iki farklı sayıdan sadece büyük olanı ekrana yazdıran bir program yazınız. (Ternary kullanınız)

public class TernaryBuyuk {
    public static void main(String[] args) {
        System.out.println("Lütfen birinci sayıyı giriniz: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int sayi1 = scanner.nextInt();

        System.out.println("Lütfen ikinci sayıyı giriniz: ");
        int sayi2 = scanner.nextInt();

        int buyukSayi = (sayi1 > sayi2) ? sayi1 : sayi2;
        System.out.println("Büyük sayı: " + buyukSayi);
    }
}