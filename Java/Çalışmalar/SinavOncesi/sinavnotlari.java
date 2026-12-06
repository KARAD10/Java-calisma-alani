// bir sınıftaki 5 öğrencinin notları int[] notlar = {45, 85, 55, 90, 35}; dizisinde tutulmaktadır.
// bir for dögüsü kurarak bu sınıfın not ortalamasını hesaplayınız ve ekrana yazdırınız.
//başka bir döngü kurarak sadece sınıf ortalamasının üzerinde not alan öğrencilerin notlarını ekrana yazdırınız.



package SinavOncesi;

public class sinavnotlari {
    public static void main(String[] args) {
        int[] notlar = {45, 85, 55, 90, 35};
        double toplam = 0;
        double ortalama;

        // A) Ortalamayı bulma
        for (int i = 0; i < notlar.length; i++) {
            toplam += notlar[i];
        }
        ortalama = toplam / notlar.length;
        System.out.println("Sınıf Ortalaması: " + ortalama);

        // B) Ortalamayı geçenleri yazdırma
        System.out.println("Ortalamayı Geçen Notlar:");
        for (int i = 0; i < notlar.length; i++) {
            if (notlar[i] > ortalama) {
                System.out.println(notlar[i]);
            }
        }
    }
}