//en büyük ve en küçük sayıyı bulan program

package Diziler;

public class EBveEKbulma {
    
    public static void main(String[] args) {
        int[] sayilar = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};

        int enBuyuk = sayilar[0];
        int enKucuk = sayilar[0];

        for (int i = 1; i < sayilar.length; i++) {
            if (sayilar[i] > enBuyuk) {
                enBuyuk = sayilar[i];
            }
            if (sayilar[i] < enKucuk) {
                enKucuk = sayilar[i];
            }
        }

        System.out.println("En Büyük Sayı: " + enBuyuk);
        System.out.println("En Küçük Sayı: " + enKucuk);
    }
}
