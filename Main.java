import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        manager.addStudent(new Student(1, "Alice", 85));
        manager.addStudent(new Student(2, "Bob", 90));

        manager.displayStudents();
        FileHandler.saveToFile(manager);

        sc.close();
    }
}
