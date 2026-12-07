package dongu2;

public class ornek7 {
    public static void main(String[] args) {
        System.out.println("\nFor Döngüsü:");
        int sayi = 13;
        long faktoriyel = 1;

        for (int i = 1; i <= sayi; i++) {
            faktoriyel *= i;
        }

        System.out.println(sayi + "! = " + faktoriyel);

        System.out.println("\nWhile Döngüsü:");
        {
            int j = 1;
            while (j <= 1) {
                System.out.println(sayi + "! = " + faktoriyel);
                j++;
            }
        }
            // Do-While Döngüsü ile faktöriyel hesaplama
            long factorialDoWhile = 1;
            int k = 1;
            do {
                factorialDoWhile *= k;
                k++;
            } while (k <= sayi);
            System.out.println("\nDo-While Döngüsü: " +"\n" +sayi + "! = " + factorialDoWhile);


    }

}

