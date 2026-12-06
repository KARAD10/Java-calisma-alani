//5 sayısının 1'den 5'e kadar olan çarpım tablosunu for, while ve do-while döngüleri kullanarak yazdıran bir Java programı.

public class ForWhileDoWhileduplicate {
    public static void main(String[] args) {
        System.out.println("For Döngüsü:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }

        System.out.println("While Döngüsü:");
        int j = 1;
        while (j <= 5) {
            System.out.println("5 x " + j + " = " + (5 * j));
            j++;
        }

        System.out.println("Do-While Döngüsü:");
        int k = 1;
        do {
            System.out.println("5 x " + k + " = " + (5 * k));
            k++;
        } while (k <= 5);
    }
}
