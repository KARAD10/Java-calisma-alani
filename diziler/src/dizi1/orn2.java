package dizi1;

public class orn2 {
    public static void main(String[] args) {

        Double[] urunFiyat = new Double[4];

        urunFiyat[0] = 20.0;
        urunFiyat[1] = 500.00;
        urunFiyat[2] = 750.75;
        urunFiyat[3] = 20.00;

        double toplam = 0;
        for (double fiyat : urunFiyat) {
            toplam += fiyat;
        }
            double ortalama = toplam / 4;

            System.out.println("elemanların toplamı: " + toplam);
            System.out.println("elemanların ort: " + ortalama);
    }
}
