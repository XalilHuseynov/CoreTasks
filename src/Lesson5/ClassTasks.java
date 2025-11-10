package Lesson5;

import java.util.Scanner;

public class ClassTasks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for(int i=0;i<20;i++){
            System.out.println("Number : "+(i+1));
        }

        System.out.println("\nTASK 2 --------------------\n");

        for(int i=0;i<50;i++){
            if(i%2==0){
                System.out.println("Cut eded: "+i);
            }
        }

        System.out.println("\nTASK 3 --------------------\n");

        for(int i =0;i<10;i++){
            System.out.println("Loop : "+(i+1)+"   I am learning Java");
        }
        System.out.println("\nTASK 4 --------------------\n");

        for(int i=0;i<10;i++){
            System.out.println("Random Number : "+((int)(Math.random()*100)));
        }
        System.out.println("\nTASK 5 --------------------\n");
        int randomNum = (int)((Math.random()*11));
        int userChoice;
        int counter=0;
        System.out.println("random number : "+randomNum);
        for (int i=0;i<3;i++){
            System.out.print("Guess number : ");
            userChoice= input.nextInt();
            counter++;
            if(userChoice==randomNum){
                System.out.println("You win the game !");
                System.out.println("The number of guees : "+counter);
                break;
            } else if (counter==3) {
                System.out.println("You did lose the game!");
                break;
            }
            else{
                System.out.println("Try again");
            }
        }

        input.nextLine();
        System.out.println("\nTASK 6 --------------------\n");
        System.out.println("Sozu daxil edin : ");
        String userWord = input.nextLine();
        int countLetter=0;
        for(int i =0;i<userWord.length();i++){
            if(userWord.charAt(i)=='a'){
                countLetter++;
            }
        }
        System.out.println("Sozun icinde "+countLetter+" qeder (A) herfi var");


        System.out.println("\n\nTASK 6 --------------------\n\n");
        int sayan=5;
        System.out.println("Sizin "+sayan+"qeder sansiniz var");
        int userTexmini;
        int texminiEded=((int)((Math.random()*20)+1));
        System.out.println("Komputerin yaratadigi reqem :"+texminiEded);
        while(sayan!=0){
            System.out.println("texmin edin  : ");
            userTexmini=input.nextInt();
            sayan--;
            if(userTexmini==texminiEded){
                System.out.println("Duz tapdiniz ! Proqram sonlandi");
                break;
            } else {
                System.out.println("Yanlis cehd! "+sayan+" qeder cehdiniz qaldi");
            }
        }
    }
}
