package StudentManagementSystem;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int userRestart;
        do{
            System.out.println("Tələbə idarə etmə programına xoş gəlmisiz!");
            System.out.print("Tələbələrin sayını qeyd edin : ");
            int studentCount = input.nextInt();
            while(studentCount<1 || studentCount>10){
                System.out.print("Tələbələrin sayı 0-10 arası olmalıdır. Sayı yenidən yazın : ");
                studentCount = input.nextInt();
            }
            String[] studentNamesArr = new String[studentCount];
            int[] studentagesArr = new int[studentCount];
            double[] studentScoreArr = new double[studentCount];
            char[]studentLetterScoreArr = new char[studentCount];
            for(int i =0; i<studentCount;i++){
                //For ilə istifadəçinin girdiyi məlumatları tələbələrə mənimsədirik
                input.nextLine();//
                System.out.print((1+i)+"-ci tələbənin adını yazın ");
                studentNamesArr[i] = input.nextLine();
                studentNamesArr[i]=studentNamesArr[i].toLowerCase();
                System.out.print((1+i)+"-ci tələbənin yaşını yazın ");
                studentagesArr[i] = input.nextInt();
                //While ile user inputlari yoxlanir
                while(studentagesArr[i]<0 || studentagesArr[i]>50){
                    System.out.print("Tələbə yaşı 0-50 arası olmalıdır. Tələbənin yaşını yenidən yazın : ");
                    studentagesArr[i] = input.nextInt();
                }
                System.out.print((1+i)+"-ci tələbənin balını yazın ");
                studentScoreArr[i] = input.nextDouble();
                while(studentScoreArr[i]>100 || studentScoreArr[i]<0 ){
                    System.out.print("Tələbə balı 0-100 aralığında olmalıdır. Tələbənin balını yenidən yazın : ");
                    studentScoreArr[i] = input.nextDouble();
                }
                if(studentScoreArr[i]>50 && studentScoreArr[i]<61){
                    studentLetterScoreArr[i]='E';
                } else if (studentScoreArr[i]>60 && studentScoreArr[i]<71) {
                    studentLetterScoreArr[i]='D';
                }else if (studentScoreArr[i]>70 && studentScoreArr[i]<81) {
                    studentLetterScoreArr[i]='C';
                }else if (studentScoreArr[i]>80 && studentScoreArr[i]<91) {
                    studentLetterScoreArr[i]='B';
                }else if(studentScoreArr[i]>90 &&studentScoreArr[i]<101){
                    studentLetterScoreArr[i]='A';
                }else{
                    studentLetterScoreArr[i]='F';
                }
            }
            System.out.println("Tələbələr yaradıldı və məlumatları daxil edildi...\n");
            System.out.print("Menyudan seçim edin və uyğun əməliyyatı icra edin");
            System.out.println("Bütün tələbələri və məlumatlarını görmək üçün -> 1");
            System.out.println("Sinifin müxtəlif statistikalarını görmək üçün -> 2");
            System.out.println("Ad ilə tələbə axtarışı üçün -> 3");
            System.out.println("Yaş aralığına görə tələbə filterləmək üçün -> 4");
            System.out.println("Tələbələrin təqaüd vəziyyətini görmək üçün  -> 5");
            System.out.println("Tələbələri xallarına görə artan və azalan sırada filterləmək üçün -> 6");
            System.out.print("Menyudan çıxış üçün -> 0\nSeçiminiz : ");
            int userChoice=input.nextInt();
            System.out.println();
            while(userChoice<0 || userChoice>6){
                System.out.print("Seçim yanlışdır. 0-6 arası seçiminizi edin : ");
                userChoice= input.nextInt();
            }//Istifadecinin menu secimlerini switch-case ile idare edirik
            while(userChoice!=0){
                switch (userChoice){
                    case 1://Teleberin melumatlarini cap etmek
                        System.out.println("Tələbə məlumatları pəncərəsi açıldı...\n");
                        for(int i=0;i<studentCount;i++){
                            System.out.println("№-"+(i+1)+"\t\tAd : "+studentNamesArr[i]+"\t\tYaş : "+studentagesArr[i]+"\t\tBal : "+studentScoreArr[i]+"("+studentLetterScoreArr[i]+")");
                        }
                        System.out.println();
                        break;
                    case 2://Sinif statistikalarini gosteririk burada(orta qiymet, orta yas, kecen ve qalanlarin sayi ,min ve max bali olan telebe
                        //Orta qiymet
                        double averageScore=0;
                        for(double scores : studentScoreArr){
                            averageScore+=scores;
                        }
                        averageScore /= studentScoreArr.length;
                        //Asagidaki kod ile noqteden sonra 2 reqem saxlayiriq
                        double averageScore2 = ((double)((int)(((averageScore %1)*100)))/100)+((int)(averageScore));
                        System.out.println("\nOrtalama bal : " +averageScore2);
                        //Ortalama yas
                        double averageAge=0;
                        for(double ages : studentagesArr){
                            averageAge+=ages;
                        }
                        averageAge /= studentagesArr.length;
                        //Asagidaki kod ile noqteden sonra 2 reqem saxlayiriq
                        double averageAge2 = ((double)((int)(((averageAge %1)*100)))/100)+((int)(averageAge));
                        System.out.println("Ortalama yaş : " +averageAge2);
                        //Dersden kecenlerin ve qalanlarin sayi
                        int countPassedStudents=0;
                        int countNotPassedStudents=0;
                        for(double scores : studentScoreArr){
                            if(scores>50){
                                countPassedStudents++;
                            }else{
                                countNotPassedStudents++;
                            }
                        }
                        System.out.println("Kəsilmiş tələbələrin sayı : "+ countNotPassedStudents+"\t\tFənni keçmiş tələbələrin sayı : "+countPassedStudents);
                        //Max ve min qiymetli telebeler ve onlarin qiymetleri
                        // 2 telebe olan halda kodun duzgun islemesi ucun sout'lari fordan sonra yazmisiq
                        double maxStudentScore=studentScoreArr[0];
                        double minStudentScore=studentScoreArr[0];
                        int tempIndexMax=0;
                        int tempIndexMin=0;
                        for(int i =0;i<studentScoreArr.length;i++){
                            if(studentScoreArr[i]<minStudentScore) {
                                minStudentScore = studentScoreArr[i];
                                tempIndexMin=i;
                            } else if (studentScoreArr[i]==minStudentScore && i!=0) {
                                tempIndexMin=i;
                            }
                            if(studentScoreArr[i]>maxStudentScore){
                                maxStudentScore=studentScoreArr[i];
                                tempIndexMax=i;
                            } else if (studentScoreArr[i]==maxStudentScore && i!=0) {
                                tempIndexMax=i;
                            }
                        }
                        System.out.println("Ən az balı olan tələbənin adı və balı : "+studentNamesArr[tempIndexMin]+" "+minStudentScore);
                        System.out.println("Ən çox balı olan tələbənin adı və balı : "+studentNamesArr[tempIndexMax]+" "+maxStudentScore);
                        System.out.println();
                        break;
                    case 3:
                        System.out.print("Nəticələrini görmək istədiyiniz tələbənin adını daxil edin : ");
                        input.nextLine();
                        String studentSearch = input.nextLine();
                        for (int i = 0; i <studentNamesArr.length ; i++) {
                            if(studentNamesArr[i].equalsIgnoreCase(studentSearch)){
                                System.out.println("Axtardığınız tələbənin adı : "+studentNamesArr[i]+"\t\tYaşı : "+studentagesArr[i]+"\t\tBalı : "+studentScoreArr[i]+"("+studentLetterScoreArr[i]+")");
                            } else if (i== studentNamesArr.length-1) {
                                System.out.println("Axtardığınız tələbə tapılmadı");
                            }
                        }
                        break;
                    case 4:
                        System.out.println("Yaş aralığını seçin... ");
                        System.out.print("Ən kiçik yaş həddi : ");
                        int filterMinAge = input.nextInt();
                        System.out.print("Ən böyük yaş həddi : ");
                        int filterMaxAge = input.nextInt();
                        int counter=0;
                        System.out.println("\nSeçdiyiniz yaş aralığında olan tələbələr :");
                        for (int i = 0; i <studentagesArr.length ; i++) {
                            if(studentagesArr[i]>filterMinAge && studentagesArr[i]<filterMaxAge){
                                System.out.println("Adı : "+studentNamesArr[i]+"\t\tYaşı : "+studentagesArr[i]);
                                counter++;
                            }
                        }
                        if(counter==0){
                            System.out.println("Bu yaş aralığında heç bir tələbə tapılmadı!");
                        }
                        break;
                    case 5:
                        System.out.println("Yalnız qiyməti A və B olan aşağıdaki tələbələr təqaüd alırlar...");
                        int counterScholar=0;
                        for (int i = 0; i <studentScoreArr.length ; i++) {
                            if(studentScoreArr[i]>80){
                                counterScholar++;
                                System.out.println("Tələbə : "+studentNamesArr[i]+"\t\tBalı : "+studentScoreArr[i]+"("+studentLetterScoreArr[i]+")");
                            }
                        }
                        if(counterScholar==0){
                            System.out.println("Sinifdə təqaüd alan tələbə yoxdur.");
                        }
                        break;
                    case 6:
                        System.out.println("Tələbələrin bala görə sıralanması aşağıdakı şəkildədir");
                        System.out.println("Azalan sıra ilə : ");
                        //Burada muveqqeti array yaradib onun uzerinde is goruruk ki , esas arrayimiz deyismez qalsin
                        double tempVariable;
                        double []tempArr = new double[studentScoreArr.length];
                        for (int i = 0; i <studentScoreArr.length ; i++) {
                            tempArr[i] = studentScoreArr[i];
                        }
                        for (int i = 0; i <tempArr.length ; i++) {
                            for (int j = 0; j <tempArr.length ; j++) {
                                if(tempArr[i]>tempArr[j]){
                                    tempVariable=tempArr[i];
                                    tempArr[i]=tempArr[j];
                                    tempArr[j]=tempVariable;
                                }
                            }
                        }
                        //Telebelerin adini da gormek ucun ic ice for'dan istifade edirik
                        for (int i = 0; i <tempArr.length ; i++) {
                            for (int j = 0; j <studentScoreArr.length ; j++) {
                                if(tempArr[i]==studentScoreArr[j]){
                                    System.out.println("Tələbənin adı : "+studentNamesArr[j]+"\t\tBalı : "+tempArr[i]+"("+studentLetterScoreArr[j]+")");
                                }
                            }
                        }
                        //Artan sira ucun tersine temporary arrayi gezirik
                        System.out.println("Artan sıra ilə : ");
                        for (int i = tempArr.length-1; i >-1 ; i--) {
                            for (int j = studentScoreArr.length-1; j >-1 ; j--) {
                                if(tempArr[i]==studentScoreArr[j]){
                                    System.out.println("Tələbənin adı : "+studentNamesArr[j]+"\t\tBalı : "+tempArr[i]+"("+studentLetterScoreArr[j]+")");
                                }
                            }
                        }
                        break;
                }
                System.out.println("Seçilmiş əməliyyat bitdi...");
                System.out.print("Yenidən əməliyyat seçə bilərsiz : ");
                userChoice= input.nextInt();
                while(userChoice<0 || userChoice>6){
                    System.out.print("Seçim yanlışdır... Yeni seçiminiz : ");
                    userChoice= input.nextInt();
                }
            }
            System.out.println("Menyudan çıxış edildi. Siz konsolu 0-a basaraq bağlaya və ya 1 seçərək programı yenidən başlada bilərsiz");
            System.out.print("Seçiminiz : ");
            userRestart=input.nextInt();
            System.out.println("\n");
            while(userRestart!=0 && userRestart!=1 ){
                System.out.print("Seçiminiz yanlışdır. 1 və ya 0 seçin : ");
                userRestart= input.nextInt();
                System.out.println("\n");
            }
        }while(userRestart!=0);
        System.out.println("Userin istəyi ilə konsoldan çıxış edildi!");
    }
}