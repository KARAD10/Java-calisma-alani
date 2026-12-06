package Diziler;

public class TekrarEdenlerSayıBulma {
    public static void main(String[] args) {
        int[] sayilar = {1, 2, 3, 4, 5, 2, 3, 6, 7, 8, 9, 10};

        System.out.println("Tekrar eden sayılar:");
        for (int i = 0; i < sayilar.length; i++) //elemanları kontrol etme 0 ile son eleman arasında i++ işlem, for ile
        {
            for (int j = i + 1; j < sayilar.length; j++) //her birini bir sonraki ile kıysslama adımı, tekrar edenleri bulmak için, j i den sonraki elemanları kontrol eder
                {
                if (sayilar[i] == sayilar[j]) //if sayı tekrar ediyorsa şarttır (!i ve j aynı sayıyı gösteriyorsa!)
                {
                    System.out.println(sayilar[i]);
                    break; //finish lineeee
                }
                }
        }
                                            }
                                    }
