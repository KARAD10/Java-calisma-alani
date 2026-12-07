package dizi1;

import java.lang.reflect.Array;
import java.util.Arrays;

public class örn1 {

public static void main(String[] args)
{

    String [] dersAdlari=new String[5];
    String[] ogrenciAdlari= {"Sude","Nisa","Hasan","Asya","Ali"};


    dersAdlari[0] ="mat ";
    dersAdlari[1]="turk ";
    dersAdlari[2] ="fizik ";
    dersAdlari[3]="tarih ";
    dersAdlari[4]="kimya ";

    System.out.println("öğrenci adları: "+ Arrays.toString(ogrenciAdlari));
    System.out.println("1. "+dersAdlari[0]);
    System.out.println("2. "+dersAdlari[1]);
    System.out.println("3. "+dersAdlari[2]);
    System.out.println("4. "+dersAdlari[3]);
    System.out.println("5. "+dersAdlari[4]);

    // for(String i:ogrenciAdlari){System.out.println(i);}
}
}
