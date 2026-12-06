// Hava sıcaklığına göre hava durumunu belirleyen bir Java programı yazınız. (Sıcaklık 5'den küçükse "Kayak", 5-15 arasında ise "Sinema", 16-25 arasında ise "Piknik", 26 ve üzeri ise "Yüzme") Ternary operatörünü kullanınız.

public class TernaryWeather {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Lütfen hava sıcaklığını giriniz: ");
        int sicaklik = scanner.nextInt(); // else-if olmadan bu tarz ternary yazmamak gereklidir. ***** UNUTMA *****
        if (sicaklik < 5) {
            System.out.println("Hava durumu: Kayak");
        } else if (sicaklik >= 5 && sicaklik <= 15) {
            System.out.println("Hava durumu: Sinema");
        } else if (sicaklik >= 16 && sicaklik <= 25) {
            System.out.println("Hava durumu: Piknik");
        } else if (sicaklik >= 26 && sicaklik <= 45) {
            System.out.println("Hava durumu: Yüzme");
        } else {
            System.out.println("Ölmemek için evden çıkmayın!");
        }
    }
    
}


/*         YANLIŞ KOD:

if (not >= 0 && not <= 100) { //Hata ayıklama: not ve geçersiz notları kontrol etme için her zaman if-else içine yazılır, aksi takdirde iki çıktı alınır.
            String sonuc = (not >= 50) ? "Geçti" : "Kaldı";
            System.out.println("Sonuç: " + sonuc);
        } else {
            System.out.println("Geçersiz not girdiniz. Lütfen 0-100 arasında bir değer giriniz.");
        }
    }
} 

*/