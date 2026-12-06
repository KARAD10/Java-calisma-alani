// 1'den 5'e kadar olan ardışık sayıların toplamını hesaplamak için Java'da for while do-while ile yazma

public class ForWhileDoWhilemath1 {
    public static void main(String[] args) {
        System.out.println("For Döngüsü:");
        int sumFor = 0;
        for (int i = 1; i <= 5; i++) {
            sumFor += i;
        }
        System.out.println("1'den 5'e kadar olan sayıların toplamı: " + sumFor);

        System.out.println("While Döngüsü:");
        int sumWhile = 0;
        int j = 1;
        while (j <= 5) {
            sumWhile += j;
            j++;
        }
        System.out.println("1'den 5'e kadar olan sayıların toplamı: " + sumWhile);

        System.out.println("Do-While Döngüsü:");
        int sumDoWhile = 0;
        int k = 1;
        do {
            sumDoWhile += k;
            k++;
        } while (k <= 5);
        System.out.println("1'den 5'e kadar olan sayıların toplamı: " + sumDoWhile);
    }
}
