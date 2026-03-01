import java.io.*;
import java.util.*;

class FileUtil {

    public static void saveToFile(ArrayList<Student> students) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"));

        for (Student s : students) {
            writer.write(s.getId() + "," + s.getName() + "," + s.getMarks());
            writer.newLine();
        }
        writer.close();
    }

    public static ArrayList<Student> loadFromFile() throws IOException {
        ArrayList<Student> list = new ArrayList<>();
        File file = new File("students.txt");

        if (!file.exists()) return list;

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            list.add(new Student(
                    Integer.parseInt(data[0]),
                    data[1],
                    Integer.parseInt(data[2])
            ));
        }
        reader.close();
        return list;
    }
}