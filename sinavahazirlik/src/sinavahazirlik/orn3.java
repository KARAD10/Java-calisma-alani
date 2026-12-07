package sinavahazirlik;

public class orn3 {
    public static void main(String[] args)
    {
        int[] notlar = {45, 85 ,55 ,90, 35};

        int toplam = 0;


        for (int i = 0; i < notlar.length; i++) {
            toplam += notlar[i];
        }
        double ortalam = (double) toplam / notlar.length;
        System.out.println("Sınıf Ortalaması: " + ortalam);

        System.out.println("Sınıf ortalamasının üzerinde not alan öğrenciler:");
        for (int i = 0; i < notlar.length; i++) {
            if (notlar[i] > ortalam) {
                System.out.println(notlar[i] );
            }
        }
    }
}

