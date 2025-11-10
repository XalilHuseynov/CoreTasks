package Lesson7;

public class ClassTask1Student {
    String name;
    int age;
    int schoolNumber;

    public ClassTask1Student(String name, int age, int schoolNumber) {
        this.name = name;
        this.age = age;
        this.schoolNumber = schoolNumber;
    }
    void showInfo(){
        System.out.println("Telebenin adi : "+name+" Yasi : "+age+" Mekteb nomresi : "+schoolNumber);
    }
}
