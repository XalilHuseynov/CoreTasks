package Lesson2;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Adinizi daxil edin : ");
        String userName = input.nextLine();
        System.out.print("Maasinizi daxil edin : ");
        double userSalary = input.nextDouble();
        double annualSalary = userSalary*12;
        double bonusSalary = annualSalary*0.1;
        double sumSalary = annualSalary+bonusSalary;
        System.out.println(userName+"-in Illik geliri: "+annualSalary+"\nBonus geliri: "+bonusSalary+"\nIllik bonuslu geliri : "+sumSalary);
        boolean isHigherMillion=false;
        if(sumSalary>1000000) {
            isHigherMillion = true;
        }
        if(isHigherMillion){
            System.out.println("Illik gelir milyondan artiqdir");
        }else{
            System.out.println("Illik gelir milyondan azdir");
        }

    }
}
