package Lesson4;

import java.util.Scanner;

public class HomeTask {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Menyu : ");
        System.out.println("Espresso  -  Latte  -  Raf  -  Mocha");
        System.out.print("Yasinizi daxil edin : ");
        int userAge = input.nextInt();
        if(userAge<18){
            System.out.println("Siz 15% yeniyetme endirimi qazandiniz");
        } else if (userAge<25) {
            System.out.println("Siz 25% telebe endirimi qazandiniz");
        }else if(userAge<65){
            System.out.println("Size endirim tetbiq olunmur");
        }else {
            System.out.println("Yaslilar ucun kofe pulsuzudur");
        }
        input.nextLine();
        System.out.println("Indi ise kofe secimi edin :");
        String userChoice = input.nextLine();
        switch (userChoice.toLowerCase()){
            case "espresso":
                System.out.println("Espresso sifarisi qebul edildi");
                break;
            case "latte" :
                System.out.println("Latte sifarisi qebul edildi");
                break;
            case "raf":
                System.out.println("Raf sifarisi qebul edildi");
                break;
            case "mocha":
                System.out.println("Mocha sifarisi qebul edildi");
                break;
            default:
                System.out.println("Secim yanlisdir !");
        }
    }
}
