//Girilen sayının tek mi çift mi olduğunu kontrol eden bir program yazınız. (Ternary kullanınız)

public class TernaryByKc {
    public static void main(String[] args) {
        System.out.println("Lütfen bir sayı giriniz: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int sayi = scanner.nextInt();
        String cikti = (sayi % 2 == 0) ? "Çifttir" : "Tektir";
        System.out.println(cikti);
    }
}

