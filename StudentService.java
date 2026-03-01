import java.util.*;

class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    // Add student
    public void addStudent(Student s) {
        students.add(s);
    }

    // Delete student by ID
    public void deleteStudent(int id) {
        students.removeIf(s -> s.getId() == id);
    }

    // Update student
    public void updateStudent(int id, String name, int marks) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(name);
                s.setMarks(marks);
            }
        }
    }

    // Merge Sort by Marks (Descending)
    public void sortByMarks() {
        students = mergeSort(students);
        assignRanks();
    }

    private ArrayList<Student> mergeSort(ArrayList<Student> list) {
        if (list.size() <= 1) return list;

        int mid = list.size() / 2;
        ArrayList<Student> left = new ArrayList<>(list.subList(0, mid));
        ArrayList<Student> right = new ArrayList<>(list.subList(mid, list.size()));

        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
    }

    private ArrayList<Student> merge(ArrayList<Student> left, ArrayList<Student> right) {
        ArrayList<Student> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getMarks() > right.get(j).getMarks()) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }

        while (i < left.size()) result.add(left.get(i++));
        while (j < right.size()) result.add(right.get(j++));

        return result;
    }

    // Assign ranks
    private void assignRanks() {
        for (int i = 0; i < students.size(); i++) {
            students.get(i).setRank(i + 1);
        }
    }

    // Binary Search by ID (Array must be sorted by ID)
    public Student searchById(int id) {
        students.sort(Comparator.comparingInt(Student::getId));
        int left = 0, right = students.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (students.get(mid).getId() == id)
                return students.get(mid);
            else if (students.get(mid).getId() < id)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return null;
    }

    public void displayAll() {
        for (Student s : students)
            System.out.println(s);
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}