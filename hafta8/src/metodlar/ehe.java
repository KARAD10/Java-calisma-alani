package metodlar;
import java.util.Scanner;
public class ehe {
    public static void main (String[]args){
        Scanner input =new Scanner(System.in);
        System.out.println("isim: ");
        String name=input.next();
        System.out.println("age: ");
        int age=input.nextInt();

        System.out.println("sayi: ");
        int sayi1=input.nextInt();
        System.out.println("sayi: ");
        int sayi2=input.nextInt();

        int toplam=sayi1+sayi2;

        dude(name, age, toplam);

    }
    static void dude(String name, int age, int toplam)
    {
    System.out.printf("I hate u %s\n", name);
    System.out.printf("yasi %d \n", age);
    System.out.printf("toplam:  %d\n", toplam);




    }


}
