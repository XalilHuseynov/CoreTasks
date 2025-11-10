package Lesson7;

public class ClassTasks {
    public static void main(String[] args) {
        System.out.println("Task 1");
        ClassTask1Student student1 = new ClassTask1Student("Khalil",15,10);
        ClassTask1Student student2 = new ClassTask1Student("Farid",21,256);
        student1.showInfo();
        student2.showInfo();
        System.out.println("\n\nTask 2");
        ClassTask2Book book1 = new ClassTask2Book("The knight","Khalil Huseynov",385);
        System.out.println("Name : "+book1.getName()+"\t\tAuthor : "+book1.getAuthor()+"\t\tPage count : "+book1.getPageCount());
        book1.setName("Java algorithms");
        book1.setPageCount(256);
        System.out.println("After edit : ");
        System.out.println("Name : "+book1.getName()+"\t\tAuthor : "+book1.getAuthor()+"\t\tPage count : "+book1.getPageCount());
    }
}
