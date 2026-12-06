// 13! faktöriyelini hesaplayan Java programları.

public class ForWhileDoWhilefactorial {
    public static void main(String[] args) {
        int number = 13;

        // For Döngüsü ile faktöriyel hesaplama
        long factorialFor = 1;
        for (int i = 1; i <= number; i++) {
            factorialFor *= i;
        }
        System.out.println("For Döngüsü ile " + number + "! = " + factorialFor);

        // While Döngüsü ile faktöriyel hesaplama
        long factorialWhile = 1;
        int j = 1;
        while (j <= number) {
            factorialWhile *= j;
            j++;
        }
        System.out.println("While Döngüsü ile " + number + "! = " + factorialWhile);

        // Do-While Döngüsü ile faktöriyel hesaplama
        long factorialDoWhile = 1;
        int k = 1;
        do {
            factorialDoWhile *= k;
            k++;
        } while (k <= number);
        System.out.println("Do-While Döngüsü ile " + number + "! = " + factorialDoWhile);
    }
}