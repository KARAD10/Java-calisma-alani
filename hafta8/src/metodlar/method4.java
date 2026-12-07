package metodlar;

import java.util.Scanner;

public class method4 {public static void main (String[]args){
    Scanner input =new Scanner(System.in);


    System.out.println("kısa kenar: ");
    int x=input.nextInt();
    System.out.println("uzun kenar: ");
    int y=input.nextInt();
    int alan=x*y;

    alanhesapla(alan);
    alanhesapla(alan);

}
    static void alanhesapla(int alan)
    {
        System.out.printf("Alan: %d", alan);

    }
}
