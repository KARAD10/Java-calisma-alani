package kararrrrr;
import java.util.Scanner;
public class orn7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("tutar gir: ");
        int tutar = input.nextInt();
         if(tutar<0)

        {
            System.out.print("sıfırdan küçük olmaz");
        }
         else if(tutar >=0 && tutar<=1000)

        {
            double kdvtutari = 1.18;
            double sonuc = tutar * kdvtutari;
            System.out.print("sonuc: " + sonuc);
        }
         else

        {
            double kdvtutari = 0.08;
            double sonuc = tutar * kdvtutari;
            System.out.print("sonuc: " + sonuc);

        }
    }
}