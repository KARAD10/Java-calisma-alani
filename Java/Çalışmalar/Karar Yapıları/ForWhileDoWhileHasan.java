// ekrana 3 kere "Hasan" yazdıran 3 program

public class ForWhileDoWhileHasan {
    public static void main(String[] args) {
        System.out.println("For Döngüsü:");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Hello Hasan");
        }

        System.out.println("\nWhile Döngüsü:");
        int j = 1;
        while (j <= 3) {
            System.out.println("Hello Hasan");
            j++;
        }

        System.out.println("\nDo-While Döngüsü:");
        int k = 1;
        do {
            System.out.println("Hello Hasan");
            k++;
        } while (k <= 3);
    }
    
}
