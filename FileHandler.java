import java.io.*;

public class FileHandler {

    static void saveToFile(StudentManager manager) {
        try {
            FileWriter fw = new FileWriter("students.txt");
            for (Student s : manager.students) {
                fw.write(s.toString() + "\n");
            }
            fw.close();
        } catch (Exception e) {
            System.out.println("File Error");
        }
    }
}