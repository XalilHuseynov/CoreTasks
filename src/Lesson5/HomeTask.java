package Lesson5;

import java.util.Scanner;

public class HomeTask {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int gameCounter = 0;
        int userChoiceForContinue = 1;
        while (userChoiceForContinue != 0) {
            int userChoice = 1;
            int userScore = 0;
            int userEnergy = 100;
            while (userChoice == 1) {
                userScore = 0;
                userEnergy = 100;
                gameCounter++;
                gameCounter++;
                System.out.println("Vulkan dolu adadasan və yaşamaq istəyirsənsə, 4 ölümcül mərhələni keçməlisən");
                System.out.println("Sənin enerjin - 100%     Sənin xalların - 0");
                System.out.println("Sənin üçün ilk sınaq indi başlayır... Xoş gəldin, Birinci Səviyyə!");
                System.out.println("Aşağıdakı 3 riyazi sualı cavabla...2ci səhvdə vulkan patlayır...");
                System.out.print("Sual №1 :      2-in 4-cü dərəcədən qüvvəti neçədir?\nCavabınız : ");
                int userAnswer = input.nextInt();
                if (userAnswer == 16) {
                    System.out.println("Birinci suala doğru cavab verdiniz və 5 xal qazandınız!");
                    userScore += 5;
                } else {
                    System.out.println("Cavab yanlışdır! Enerjiniz 5 qədər azaldı... Bu leveli keçmək üçün növbəti 2 suala düz cavab verməlisiniz!");
                    userEnergy -= 5;
                }
                System.out.print("Sual №2:      5 factorial neçəyə bərabərdir?\nCavabınız : ");
                userAnswer = input.nextInt();
                if (userAnswer == 120) {
                    System.out.println("Ikinci suala doğru cavab verdiniz və 5 xal qazandınız!");
                    userScore += 5;
                } else {
                    System.out.println("Cavab yanlışdır! Enerjiniz 5 qədər azaldı... ");
                    userEnergy -= 5;
                }
                if (userEnergy == 90) {
                    System.out.println("BOOOM ! Siz 2 yanlış etdiniz və vulkan partladı :(( \t Sizin enerjiniz : " + userEnergy + "\tSizin xallarınız : " + userScore);
                    System.out.print("Yeniden başlamaq üçün 1 , ada simulyatorunu bağlamaq üçün 0 seçin\nSeçiminiz : ");
                    userChoice = input.nextInt();
                    while (userChoice != 0 && userChoice != 1) {
                        System.out.println("Seçim yanlışdır! Yenidən seçim edin!");
                        userChoice = input.nextInt();
                    }
                } else {
                    System.out.print("Sual №3:      Üçbucağın daxili bucaqlarının cəmi neçə dərəcədit?\nCavabınız : ");
                    userAnswer = input.nextInt();
                    if (userAnswer == 180) {
                        System.out.println("\nÜçüncü suala doğru cavab verdiniz və 5 xal qazandınız! Riyazi suallar mərhələsini keçdiniz ! ! !");
                        userScore += 5;
                        break;
                    } else {
                        if (userEnergy == 100) {
                            System.out.println("Cavab yanlışdır! Enerjiniz 5 qədər azaldı... Lakin riyazi suallar mərhələsini keçdiniz ! ! !");
                            userEnergy -= 5;
                            break;
                        } else {
                            userEnergy -= 5;
                            System.out.println("Artıq ikinci yanlış cavab oldu və bu mərhələni keçə bilmədiz!\t Sizin enerjiniz " + userEnergy + "\tSizin xallarınız : " + userScore);
                            System.out.print("Yeniden başlamaq üçün 1 , ada simulyatorunu bağlamaq üçün 0 seçin\nSeçiminiz : ");
                            userChoice = input.nextInt();
                            while (userChoice != 0 && userChoice != 1) {
                                System.out.println("Seçim yanlışdır! Yenidən seçim edin!");
                                userChoice = input.nextInt();
                            }
                        }
                    }
                }
                if (userChoice == 1) {
                    System.out.println("\n\nSiz " + (gameCounter + 1) + "-ci dəfə oyunu başlatdız!");
                }
            }

            int oyunhaqqi = 3;
            if (userEnergy > 90) {
                System.out.println("Ikinci merhele baslayir !   Sizin enerjiniz " + userEnergy + "\tSizin xallarınız : " + userScore);
                System.out.println("Siz qaranlıq mağaradasız, qarşınızda 6 otaq var və təsadüfi seçilmiş bir otaqda məşalə var...");
                System.out.println("Sizə 3 şans verilir, əgər məşalə olan otağı tapsaz qırıq körpüyə yollana biləcəksiz.");
                int randNum = (int) ((Math.random() * 6 + 1));
                int userRandNumChoice;
                System.out.println("RANDOM RƏQƏM : "+randNum);
                System.out.print("İlk təxmininizi edin : ");
                for (int i = 0; i < oyunhaqqi; i++) {
                    if (i == 2) {
                        System.out.print("Bu sizin son şansınızdır... Seçiminizi edin : ");
                        userRandNumChoice = input.nextInt();
                        if (userRandNumChoice == randNum) {
                            System.out.println("\nWOW ! Siz məşaləni tapdız! Beləliklə mağaranın doğru çıxışına yollanırsız. ");
                            System.out.println("Eyni zamanda 5 xal qazandınızz və enerjiniz yeniləndi");
                            userScore += 5;
                            userEnergy = 100;
                            break;
                        } else {
                            System.out.println("Təəssüf ki siz bu mərhələdə məşaləni tapa bilmədiz və adada vulkan patladı!");
                            System.out.print("Konsoldan çıxış üçün 0    -     Yenidən başlamaq üçün 1 seçin : ");
                            userChoiceForContinue = input.nextInt();
                            while (userChoiceForContinue != 0 && userChoiceForContinue != 1) {
                                System.out.println("Seçim yanlışdır! Yenidən seçim edin!");
                                userChoiceForContinue = input.nextInt();
                            }
                            break;
                        }
                    }
                    userRandNumChoice = input.nextInt();
                    if (userRandNumChoice == randNum) {
                        System.out.println("\nWOW ! Siz məşaləni tapdız! Beləliklə mağaranın doğru çıxışına yollanırsız. ");
                        System.out.println("Eyni zamanda 5 xal qazandınızz və enerjiniz yeniləndi");
                        userScore += 5;
                        userEnergy = 100;
                        break;
                    } else if (i < 1) {
                        System.out.println("Seçim yanlışdır...");
                        System.out.print("Yenidən seçiminizi edin : ");
                    }
                }
                if(userChoiceForContinue==0){
                    System.out.println("İstifadəçi istəyi ilə konsoldan çıxış edildi...");
                } else if (userEnergy!=100 ) {
                    System.out.println("\nSiz " + (gameCounter + 1) + "-ci dəfə oyunu başlatdız!\n");
                }
            } else {
                System.out.println("Oyunçunun istəyi ilə konsoldan çıxış edildi\n");
                break;
            }
            if (userEnergy == 100 && userScore >= 15) {
                System.out.println("\nÜçüncü mərhələyə xoş gəlmisiz ! ! !");
                userChoiceForContinue = 0;
                System.out.println("İndi sınıq körpüdəsiz və yol iki tərəfə bölünür... Yalnız doğru olanı seçsəz vulkan qapılarına yollanacaqsız");
                System.out.println("Doğru seçim halında 20 xal qazanacaqsız...Burada risk çox olduğu üçün enerjiniz 30 qədər azalacaq");
                System.out.print("Seçiminizi L (sol) və ya R (sağ) şəklində edin : ");
                char bridgeChoice;
                input.nextLine();
                bridgeChoice = input.nextLine().charAt(0);
                while (bridgeChoice != 'L' && bridgeChoice != 'R' && bridgeChoice != 'r' && bridgeChoice != 'l') {
                    System.out.print("Seçim yanlışdır, yenidən seçin : ");
                    bridgeChoice = input.nextLine().charAt(0);
                }
                if (bridgeChoice == 'L' || bridgeChoice == 'l') {
                    System.out.print("Siz yanlış seçim etdiniz və lavanın içinə düşdüz\nOyunu yenidən başlamaq üçün 1    -----    Konsoldan çıxış üçün 0 seçin : ");
                    userChoiceForContinue = input.nextInt();
                    while (userChoiceForContinue != 0 && userChoiceForContinue != 1) {
                        System.out.print("Seçim yanlışdır! Yenidən seçim edin : ");
                        userChoiceForContinue = input.nextInt();
                    }
                    if (userChoiceForContinue == 0) {
                        System.out.println("Oyunçunun istəyi ilə konsoldan çıxış edildi");

                        break;
                    }
                }else {
                    System.out.println("\nSeçim doğrudur... Siz sağ qaldız və qapılara yollandız ");
                    userEnergy-=30;
                    userScore+=20;
                    System.out.println("Önünüzdə 3 qapı var... Helikopter isə sizdən uzaqlığı 20 metr, hündürlük fərqi 5 metr olmaqla sizdən hündürlükdə yerləşib... Dərədən isə lava axır");
                    System.out.println("Birinci qapının ardında lavadan qorunmaq üçün xüsusi geyim var" );
                    System.out.println("İkinci qapının ardında qarşı tərəfə keçmək üçün Zipline ləvazimatları var");
                    System.out.println("Üçüncü qapının ardında isə lavaya dözümlü obsidian daşlar var");
                    System.out.print("Otaq seçiminizi rəqəmlə daxil edin : ");
                    int finalChoice ;
                    finalChoice=input.nextInt();
                    while(finalChoice!=1 && finalChoice!=2 && finalChoice!=3){
                        System.out.print("Seçim yanlışdır...Yenidən seçim edin : ");
                        finalChoice=input.nextInt();
                    }
                    switch (finalChoice){
                        case 1:
                            System.out.println("Sizin ikinci mərhələdə qazandığınız məşalə lavanı keçərkən əridi və helikopterin yolunu tapa bilmədiz.");
                            System.out.print("Konsoldan çıxış üçün 0      ------      Yenidən başlamaq üçün 1 seçin  : ");
                            userChoiceForContinue = input.nextInt();
                            while (userChoiceForContinue != 0 && userChoiceForContinue != 1) {
                                System.out.print("Seçim yanlışdır! Yenidən seçim edin : ");
                                userChoiceForContinue = input.nextInt();
                            }
                            break;
                        case 2:
                            System.out.println("Seçiminiz yanlış oldu, zipline üçün sizin olduğunuz yer son nöqtədir. Çünki siz hündürlük olaraq aşağıdasız.");
                            System.out.print("Konsoldan çıxış üçün 0      ------      Yenidən başlamaq üçün 1 seçin  : ");
                            userChoiceForContinue = input.nextInt();
                            while (userChoiceForContinue != 0 && userChoiceForContinue != 1) {
                                System.out.print("Seçim yanlışdır! Yenidən seçim edin : ");
                                userChoiceForContinue = input.nextInt();
                            }
                            break;
                        case 3:
                            System.out.println("Əlaaa ! Doğru məntiq obsidiant daşlarla səth düzəldib dərəni keçdiz !");
                            System.out.println("Sizin enerjiniz : "+userEnergy+"    Sizin xallarınız : "+userScore);
                            if (userScore>35){
                                userChoiceForContinue=2;
                                System.out.println("Professional bitiriş   ***************   oyunu heç bir səhv etmədən bitirdiz");
                                System.out.println("Oyun bitdiyi üçün konsoldan çıxış edildi");
                                break;
                            }
                            else{
                                userChoiceForContinue=2;
                                System.out.println("Siz adadan qaçmağı bacardız ancaq ilk mərhələdə səhv etdiniz... Adanı yaralı şəkildə tərk etdiniz");
                                System.out.println("Oyun bitdiyi üçün konsoldan çıxış edildi");
                                break;
                            }
                    }
                }
                if(userChoiceForContinue==2){
                    break;
                }
                if (userChoiceForContinue == 0) {
                    System.out.println("Oyunçunun istəyi ilə konsoldan çıxış edildi");
                    break;
                }
                System.out.println("\n\nSiz " + (gameCounter + 1) + "-ci dəfə oyunu başlatdız!");
            }
        }
    }
}
