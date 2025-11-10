package Lesson4;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Yasinizi daxil edin: ");
        int userAge= input.nextInt();
        if(userAge<18){
            System.out.println("Girise icaze verilmedi");
        } else{
            System.out.println("Girise icaze verildi");
        }
    }

}
