package SinavOncesi;

import java.util.Scanner;

public class kacinciyuzyilswitchcase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Yıl Giriniz: ");
        int yil = input.nextInt();
        int yuzyil;

        switch (yil / 100) {
            case 0:
                yuzyil = 1;
                break;
            case 1:
                yuzyil = 2;
                break;
            case 2:
                yuzyil = 3;
                break;
            case 3:
                yuzyil = 4;
                break;
            case 4:
                yuzyil = 5;
                break;
            case 5:
                yuzyil = 6;
                break;
            case 6:
                yuzyil = 7;
                break;
            case 7:
                yuzyil = 8;
                break;
            case 8:
                yuzyil = 9;
                break;
            case 9:
                yuzyil = 10;
                break;
            case 10:
                yuzyil = 11;
                break;
            case 11:
                yuzyil = 12;
                break;
            case 12:
                yuzyil = 13;
                break;
            case 13:
                yuzyil = 14;
                break;
            case 14:
                yuzyil = 15;
                break;
            case 15:
                yuzyil = 16;
                break;
            case 16:
                yuzyil = 17;
                break;
            case 17:
                yuzyil = 18;
                break;
            case 18:
                yuzyil = 19;
                break;
            case 19:
                yuzyil = 20;
                break;
            default:
                yuzyil = (yil / 100) + ((yil % 100 == 0) ? -1 : +1);
        }

        System.out.println(yil + " yılı " + yuzyil + ". yüzyıldır.");
    }
}
