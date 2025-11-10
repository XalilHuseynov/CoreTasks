package Lesson4;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Operatorlari ve reqemleri daxil edin");
        System.out.println("*    /     -    +");
        System.out.print("Reqem 1 : ");
        int num1 = input.nextInt();
        System.out.print("Reqem 2 : ");
        int num2= input.nextInt();
        System.out.println("Operator secimi: ");
        char operator = input.next().charAt(0);
        int result =0;
        switch(operator){
            case '+':
                result = num1+num2;
                System.out.println(num1+"+"+num2+"="+result);
                break;
            case '*':
                result = num1*num2;
                System.out.println(num1+"*"+num2+"="+result);
                break;
            case '-':
                result = num1 -num2;
                System.out.println(num1+"-"+num2+"="+result);
                break;
            case '/':
                if(num2!=0){
                    result = num1/num2;
                    System.out.println(num1 + "/" + num2 + "=" + result);
                    break;
                } else{
                    System.out.println("0-a bolmek mumkun deyil!");
                    break;
                }
            default:
                System.out.println("Operator secimi yanlisdir!");
        }
    }
}
