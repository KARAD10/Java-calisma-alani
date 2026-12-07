package kararrrrr;

import java.util.Scanner;

public class kararrrrr {
    public static void main(String[] args) {


        //ours
/*
        System.out.println("sayı giriniz: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        double sayi = scanner.nextDouble();
        String cikti = (sayi % 2 == 0) ? "çift işte." : "tektir";
        System.out.println(cikti);

        //h

        int sayi=13;
        String sonuc= sayi%2==0 ? "bu sayi çifttir": "bu sayi tek";
        System.out.println(sonuc);
*/

        //karar yapısı 2
/*
        System.out.println("1.sayıyı giriniz: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int sayi1=scanner.nextInt();
        System.out.println("2.sayıyı giriniz: ");
        int sayi2=scanner.nextInt();

        int bsayi= (sayi1>sayi2) ? "1.sayi büyük" : "2.sayi b";
        System.out.println("bsayi"+ bsayi);
*/

/*/
        Scanner input =new Scanner(System.in);
        System.out.println("1.sayıyı giriniz: ");
        int sayi1=input.nextInt();
        System.out.println("2.sayıyı giriniz: ");
        int sayi2=input.nextInt();
        String sonuc= sayi1>sayi2 ? "birinci sayi büyükmüş sanırım" : "ikincisi büyük işte ne uğraşıyon";
        System.out.println(sonuc);
*/


        // karar yapısı 3
        /*
        Scanner input =new Scanner(System.in);
        System.out.println("sınav notu: ");
        int not=input.nextInt();

        if (not>=0 && not<=101){
        String sinav= (not>=50) ? "geçti. notu: "+ not : "kaldı. notu: "+ not;
        System.out.println(sinav);
        }
        else
        {
            System.out.println("geçersiz not.");
        }
         */

       // I fucked up
        /*
        Scanner input =new Scanner(System.in);
        System.out.println("sayi girrr!!: ");
        int sayi=input.nextInt();
        if(sayi==0) {

            System.out.println("nötr");
        }
        else if(sayi<0 && sayi>0) {
            String p = (sayi == 0) ? "pozitif " : "negatif ";
            System.out.println("nötr");
        }

         */
        //true one
        /*
        Scanner input =new Scanner(System.in);
        System.out.println("sayi girrr!!: ");
        int sayi=input.nextInt();

        String n = sayi==0 ? "bu nötr:": sayi<0 ? "negatif" : "bu pozitif";
        System.out.println(n);
       */

        /*
        Scanner input =new Scanner(System.in);
        System.out.println("NOTUNU GIR!!: ");
        int not=input.nextInt();

        String n = not>=90 ? "AA": not>70 ? "BB": not>50 ? "CC": not>30 ? "DD" : "FF";;
        System.out.println(n);


         */
        //0-5 -kayak
        //5-15 -
        //15-20 -piknik
        //25 -deniz


        /*
        Scanner input =new Scanner(System.in);
        System.out.println("hava durumu ");
        int c=input.nextInt();

        if (c>=0 && c<=5){
            String etkinlik= (c>=0) ? "kayak": "";
            System.out.println(etkinlik);
        }
        else if(c>5 && c<=15){
            String etkinlik= (c>=5) ? "sinema": "";
            System.out.println(etkinlik);
        }
        else if(c>15 && c<=20){
            String etkinlik= (c>=15) ? "piknik": "";
            System.out.println(etkinlik);
        }
        else if(c>20 && c<=25){
            String etkinlik= (c>=20) ? "deniz": "";
            System.out.println(etkinlik);
        }
        else {
            String etkinlik= (c>25) ? "erimek istemiyosan otur evinde": "";
            System.out.println(etkinlik);
        }
         */

        //karar yapisi 2 hafta 4

        /* sude yaptı hocam
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("tutarı giriniz: ");
        double tutar = scanner.nextDouble();

        double kdvOrani = (tutar >= 0 && tutar < 1000) ? 0.18 : (tutar >= 1000) ? 0.08 : -1;

        if (kdvOrani == -1) {
            System.out.println("Gecersiz tutar. 0 ve uzeri bir deger gir!!!");
        } else {
            double kdvTutari = tutar * kdvOrani;
            double toplamTutar = tutar + kdvTutari;
            System.out.println("KDV Tutarı: " + kdvTutari);
            System.out.println("Toplam Tutar: " + toplamTutar);
        }
        */
        /*hoca
        Scanner input =new Scanner(System.in);
        System.out.println("tutar gir ");
        int tutar=input.nextInt();
         if (tutar<0)
         {
             System.out.print("sıfırdan küçük olmaz");
         }
         else if(tutar>=0 && tutar<=1000)
         {
             double kdvtutari=0.18;
             double sonuc=tutar*kdvtutari;
             System.out.print("sonuc: " + sonuc);
         }
         else{
             double kdvtutari=0.08;
             double sonuc=tutar*kdvtutari;
             System.out.print("sonuc: " + sonuc);

         }
         */


        //else if2
        //km başı 13,12 // min ödencek 100 // taksimetre 50 ile açılcak
        /*
        Scanner input =new Scanner(System.in);
        System.out.println("km: ");
        int k=input.nextInt();

        if (0<k && k<4)
        {
            System.out.print("öndencek tutar: 100");
        }
        else if (k>=5)
        {
          double tutar=(k*13.20)+50;
          System.out.print("ödencek: " + tutar +"$");
        }
        else
        {
            System.out.print("geçerli değer gir pls zamanda yolculuk yapmyıoz");
        }
        */

        //switch-case
        //  12-1-2/3-4-5/6-7-8/9-10-11

        /*
        Scanner input =new Scanner(System.in);
        System.out.println("ay: ");
        int ay=input.nextInt();

        switch (ay)
        {
            case 12,1,2:
        {
            System.out.println("bu ay kış yaşıyon kaptan");
        }
        break;
            case 3:
            case 4:
            case 5:
        {
            System.out.println("bu ay ilkbahar piknik?");
        }
        break;
            case 6:
            case 7:
            case 8:
            {
                System.out.println("bu ay yaz denize gidebilirsin kaptan");
            }
            break;
            case 9:
            case 10:
            case 11:
            {
                System.out.println("bu ay sonabahar kaptaaaan donuyom");
            }
            break;

            default:
                System.out.print("kaptan naptın ya uçma sende");
            }
         */
         //switch case2 fuck ı gve up


        /*
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen mesafeyi giriniz (km): ");
        double mesafe = input.nextDouble();
        System.out.print("Lütfen yaşınızı giriniz: ");
        int yas = input.nextInt();
        System.out.print("Lütfen yolculuk tipini giriniz (1: Tek yön, 2: Gidiş-dönüş): ");
        int yolculukTipi = input.nextInt();

        double biletUcreti = mesafe * 0.10;
        double indirimliUcret = (yas < 12) ? biletUcreti * 0.5 : (yas <= 24) ? biletUcreti * 0.9 : (yas > 65) ? biletUcreti * 0.7 : biletUcreti;
        double toplamUcret = (yolculukTipi == 2) ? indirimliUcret * 2 * 0.8 : indirimliUcret;

        String sonuc = (mesafe > 0 && yas > 0 && (yolculukTipi == 1 || yolculukTipi == 2)) ? "Toplam bilet ücreti: " + toplamUcret + " TL" : "Hatalı giriş.";
        System.out.println(sonuc);
         */

        //not teach
        /*
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen gidilecek mesafeyi giriniz (km): ");
        double mesafe = input.nextDouble();
        System.out.print("Lütfen yaşınızı giriniz: ");
        int yas = input.nextInt();
        System.out.print("Lütfen yolculuk tipini giriniz (1: Tek Yön, 2: Gidiş-Dönüş): ");
        int yolculukTipi = input.nextInt();

        if (mesafe > 0 && yas > 0 && (yolculukTipi == 1 || yolculukTipi == 2)) {
            double biletUcreti = mesafe * 0.10;
            double indirimOrani = (yas < 12) ? 0.50 : (yas >= 12 && yas <= 24) ? 0.10 : (yas > 65) ? 0.30 : 0.0;
            biletUcreti -= biletUcreti * indirimOrani;

            switch (yolculukTipi) {
                case 1:
                    // Tek yön, ücret değişmez
                    break;
                case 2:
                    // Gidiş-Dönüş, %20 indirim uygulanır
                    biletUcreti += biletUcreti +(biletUcreti * 0.20);
                    break;
            }

            System.out.println("Toplam bilet ücreti: " + biletUcreti + " TL");
        } else {
            System.out.println("Hatalı giriş yaptınız. Lütfen geçerli değerler giriniz.");
        }

         */


        Scanner input =new Scanner(System.in);
        System.out.println("Gün: ");
        String hafta=input.next();

        switch (hafta)
        {
            case "pazartesi","Pazartesi","PAZARTESI":
            {
                System.out.println("haftanın 1.günü");
            }
            break;
            case "Salı","salı","SALI":
            {
                System.out.println("haftanın 2.günü");
            }
            break;
            case "Çarşamba","çarşamba","ÇARŞAMBA":
            {
                System.out.println("haftanın 3.günü");
            }
            break;
            case "perşembe","Perşembe","PERŞEMBE":
            {
                System.out.println("haftanın 4.günü");
            }
            break;
            case "cuma","Cuma","CUMA":
            {
                System.out.println("haftanın 5.günü");
            }
            break;
            case "cumartesi":
            {
                System.out.println("haftanın 6.günü");
            }
            break;
            case "pazar":
            {
                System.out.println("haftanın 7.günü");
            }
            break;

            default:
                System.out.print("kaptan naptın ya uçma sende");
        }


    }
}
