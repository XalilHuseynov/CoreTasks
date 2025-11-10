package Lesson4;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Qehreman secin : ");
        System.out.println("Superman (1)    -     Thor (2)     -     Hulk (3)");
        int userChoice = input.nextInt();
        switch (userChoice){
            case 1:
                System.out.println("superman secildi");
                break;
            case 2:
                System.out.println("Thor secildi");
                break;
            case 3:
                System.out.println("Hulk secildi");
                break;
            default:
                System.out.println("Yanlis secim !");
        }
    }
}
