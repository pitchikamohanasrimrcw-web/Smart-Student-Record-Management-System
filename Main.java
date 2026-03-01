import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        // Load existing data
        service.getStudents().addAll(FileUtil.loadFromFile());

        while (true) {
            System.out.println("\n1.Add 2.Update 3.Delete 4.Search 5.Sort 6.Display 7.Save 8.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ID Name Marks: ");
                    service.addStudent(new Student(sc.nextInt(), sc.next(), sc.nextInt()));
                    break;

                case 2:
                    System.out.print("ID Name Marks: ");
                    service.updateStudent(sc.nextInt(), sc.next(), sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    service.deleteStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    Student s = service.searchById(sc.nextInt());
                    System.out.println(s == null ? "Not Found" : s);
                    break;

                case 5:
                    service.sortByMarks();
                    System.out.println("Sorted by Marks & Ranked!");
                    break;

                case 6:
                    service.displayAll();
                    break;

                case 7:
                    FileUtil.saveToFile(service.getStudents());
                    System.out.println("Saved to file!");
                    break;

                case 8:
                    return;
            }
        }
    }
}