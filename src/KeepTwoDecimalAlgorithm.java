public class KeepTwoDecimalAlgorithm {
    public static void main(String[] args) {
        //This algorithm keeps two decimals and combine with integer part
        double variable=28.4635146;
        System.out.println("Given number : "+variable);
        double num2 = (variable %1)*100;
        int num3 = (int)(num2);
        double num4= ((double)num3/100);
        double result= num4+((int)(variable));
        System.out.println("Result : "+result);

    }
}
/*
//Shorter Version
import java.util.Scanner;
public class Checking {
    public static void main(String[] args) {
        double variable=21.65712395;
        System.out.println("Given number : "+variable);
        double result= ((double)((int)(((variable %1)*100)))/100)+((int)(variable));
        System.out.println("Result : "+result);
    }
}
*/
