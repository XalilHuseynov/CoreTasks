package Lesson2;
import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Qelem sayini daxil edin : ");
        int qelemSayi = input.nextInt();
        System.out.print("Kagiz sayini daxil edin :");
        int kagizSayi = input.nextInt();
        System.out.print("Marker sayini daxil edin :");
        int markerSAyi = input.nextInt();
        int umumiStok =kagizSayi+qelemSayi+markerSAyi;
        System.out.println("Stokda umumilikde "+umumiStok+" eded mehsul var");
        System.out.println("Qelemler umumi stokun "+((qelemSayi*100)/umumiStok)+" %-ni teskil edir");
        System.out.println("Kagizlar umumi stokun "+((kagizSayi*100)/umumiStok)+" %-ni teskil edir");
        System.out.println("Markerler umumi stokun "+((markerSAyi*100)/umumiStok)+" %-ni teskil edir");
        if(umumiStok>10){
            System.out.println("Umumi stok sayi 10dan boyukdur");
        }else{
            System.out.println("Umumi stok sayi 10-dan kicikdir");
        }
    }
}
