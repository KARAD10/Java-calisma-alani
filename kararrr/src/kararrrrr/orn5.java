package kararrrrr;
import java.util.Scanner;
public class orn5 {
    public static void main(String[] args) {/*
        //else if2
        //km başı 13,12
        // min ödencek 100
        // taksimetre 50 ile açılcak
        Scanner input = new Scanner(System.in);
        System.out.print("km: ");
        int k = input.nextInt();

        if (0 < k && k <= 4) {
            System.out.print("öndencek tutar: 100");
        } else if (k >= 5) {
            double tutar = (k * 13.20) + 50;
            System.out.print("ödencek: " + tutar + "$");
        } else {
            System.out.print("geçerli değer gir pls zamanda yolculuk yapmıyoz");

            */
            Scanner input = new Scanner(System.in);
            System.out.print("Lütfen gidilen mesafeyi giriniz (km): ");
            double mesafe = input.nextDouble();

            double odenenTutar = (mesafe > 0) ? ((mesafe * 13.20) + 50) : 0;
            double sonuc = (odenenTutar < 100) ? 100 : odenenTutar;

            System.out.println("Ödenecek tutar: " + sonuc + " TL");
        }
    }


