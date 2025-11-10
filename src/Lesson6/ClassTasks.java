package Lesson6;

import java.util.Arrays;

public class ClassTasks {
    public static void main(String[] args) {
        //Task1
        int []numbers={143,642,64,24,53};
        for(int i =0;i< numbers.length;i++){
            System.out.println("Massiivin "+(i+1)+"-ci elementi "+numbers[i]);
        }
        System.out.println();
        //Task2
        int []numbers2 = {11,22,33,100,1000};
        int result =0;
        for (int i = 0; i < numbers2.length ; i++) {
            result+=numbers2[i];
        }
        System.out.println("Result : "+result);
        System.out.println();
        //Task3
        int []numbers3 = {234,462,23,88,15,7};
        System.out.print("Numbers : ");
        for(int nums3:numbers3){
            System.out.print(nums3+" ");
        }
        Arrays.sort(numbers3);
        System.out.print("\nArray after sorting : ");
        for(int nums3:numbers3){
            System.out.print(nums3+" ");
        }
        System.out.println();
        //Task4
        int[]numbers4= {165,513,120,854,1012,25};
        int maxNum=numbers4[0];
        int minNum=numbers4[0];
        for( int nums4: numbers4){
            if(nums4>maxNum) maxNum=nums4;
            if(nums4<minNum)minNum=nums4;
        }
        System.out.println("Minimum number : "+minNum);
        System.out.println("Maximum number : "+maxNum);
        System.out.println();
        //Task5
        int[]numbers5= {12,45,23,4651,65,18,4,25,19,85,75};
        double average=0;
        for(int nums5 :numbers5){
            average+=nums5;
        }
        double variable=(average/numbers5.length);
        double result2= ((double)((int)(((variable %1)*100)))/100)+((int)(variable));
        System.out.println("Nəticə : "+result2);
        System.out.println();
    }
}
