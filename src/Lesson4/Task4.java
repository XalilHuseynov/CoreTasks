package Lesson4;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Menyudan secim edin : ");
        System.out.println("Peperoni---Qarisiq---Margarita---Vegan---Special");
        String istifadeciSecimi = input.nextLine();
        switch (istifadeciSecimi.toLowerCase()){
            case "peperoni":
                System.out.println("Peperoni pizza sifarisi qebul edildi");
                break;
            case "qarisiq":
                System.out.println("Qarisiq pizza sifarisi qebul edildi");
                break;
            case "margarita":
                System.out.println("Margarita pizza sifarisi qebul edildi");
                break;
            case "vegan":
                System.out.println("Vegan pizza sifarisi qebul edildi");
                break;
            case "special":
                System.out.println("Special pizza sifarisi qebul edildi");
                break;
            default:
                System.out.println("Secim yanlisdir !");
        }
    }
}


