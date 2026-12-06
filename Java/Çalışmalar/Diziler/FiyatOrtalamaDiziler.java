package Diziler;

public class FiyatOrtalamaDiziler {
    
    public static void main(String[] args) {
        double[] fiyatlar = new double[5];
        fiyatlar[0] = 10.5;
        fiyatlar[1] = 20.75;
        fiyatlar[2] = 15.0;
        fiyatlar[3] = 30.25;
        fiyatlar[4] = 25.5;

        double toplam = 0;
        for (double fiyat : fiyatlar) {
            toplam += fiyat;
        }


        //toplamını bulma
        double toplamFiyat = 0;
        System.out.println("Fiyatlar:");
        for (double fiyat : fiyatlar) {
            System.out.println(fiyat);
            toplamFiyat += fiyat;
        }
        System.out.println("Fiyatların Toplamı: " + toplamFiyat);
    
        double ortalama = toplam / fiyatlar.length;
        System.out.println("Fiyatların Ortalaması: " + ortalama);
    }

}
