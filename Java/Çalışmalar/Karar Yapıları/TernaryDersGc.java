// Bir öğrencinin 0-100 arasında aldığı notu değerlendirip, 50 ve üzeri ise "Geçti", 50'nin altında ise "Kaldı" yazdıran bir Java programı yazınız. Ternary operatörünü kullanınız.

public class TernaryDersGc {
    public static void main(String[] args) {
        System.out.println("Lütfen öğrencinin notunu giriniz: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int not = scanner.nextInt();
        if (not >= 0 && not <= 100) { //Hata ayıklama: not ve geçersiz notları kontrol etme için her zaman if-else içine yazılır, aksi takdirde iki çıktı alınır.
            String sonuc = (not >= 50) ? "Geçti" : "Kaldı";
            System.out.println("Sonuç: " + sonuc);
        } else {
            System.out.println("Geçersiz not girdiniz. Lütfen 0-100 arasında bir değer giriniz.");
        }
    }
}

// Ya da (hatalı kod)
/*
public class TernaryDersGc {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Lütfen öğrencinin notunu giriniz: ");
        int not = scanner.nextInt();

        String sonuc = (not >= 50) ? "Geçti" : "Kaldı";
        System.out.println("Sonuç: " + sonuc);
    }
}
*/
