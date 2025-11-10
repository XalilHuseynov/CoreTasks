package Lesson2;
import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Kaktus siresinin miqdarini ml olaraq daxil et");
        int kaktusSire = input.nextInt();
        System.out.println("Banan siresinin miqdarini ml olaraq daxil et");
        int bananSire = input.nextInt();
        int stekanSayi = ((kaktusSire+bananSire)/250);
        System.out.println("Bu "+stekanSayi+" stekan sire edir");
    }
}
