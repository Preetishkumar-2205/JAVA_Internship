import java.io.*;
import java.util.*;

public class StudentManagementSystem {
    static final String FILE = "students.txt";
    static Map<Integer, Student> students = new HashMap<>(); 
    static Scanner sc = new Scanner(System.in);

    static class Student {
        int roll;
        String name, dept;

        Student(int roll, String name, String dept) {
            this.roll = roll;
            this.name = name;
            this.dept = dept;
        }
    }

    public static void main(String[] args) {
        load();
        while (true) {
            System.out.println("\n1.Add 2.View 3.Search 4.Edit 5.Delete 6.Departments 7.Exit");
            try {
                int choice = readInt("Choice: ");
                switch (choice) {
                    case 1:add(); break;
                    case 2: view(); break;
                    case 3: print(find(readInt("Roll no: "))); break;
                    case 4: edit(); break;
                    case 5: delete(); break;
                    case 6: departments(); break;
                    case 7: return;
                    default: System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static String readText(String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim();
        if (s.isEmpty() || s.contains(",")) {
            throw new IllegalArgumentException("Value cannot be empty or contain commas");
        }
        return s;
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static Student find(int roll) {
        Student s = students.get(roll);
        if (s == null) throw new IllegalArgumentException("Student not found");
        return s;
    }

    static void add() {
        int roll = readInt("Roll no: ");
        if (students.containsKey(roll)) {
            throw new IllegalArgumentException("Roll no already exists");
        }
        students.put(roll, new Student(roll, readText("Name: "), readText("Department: ")));
        save();
    }

    static void print(Student s) {
        System.out.println(s.roll + " | " + s.name + " | " + s.dept);
    }

    static void view() {
        List<Student> list = new ArrayList<>(students.values());
        list.sort(Comparator.comparingInt(s -> s.roll));
        if (list.isEmpty()) System.out.println("No records");
        print(list);
    }

    // method overloading: same name, different parameter
    static void print(List<Student> list) {
        for (Student s : list) print(s);
    }

    static void edit() {
        Student s = find(readInt("Roll no: "));
        String name = readText("New name: ");
        String dept = readText("New department: ");
        s.name = name;
        s.dept = dept;
        save();
    }

    static void delete() {
        Student s = find(readInt("Roll no: "));
        students.remove(s.roll);
        save();
        System.out.println("Deleted");
    }

    static void departments() {
        Set<String> depts = new HashSet<>(); // keeps unique values only
        for (Student s : students.values()) depts.add(s.dept);
        System.out.println(depts);
    }

    static void save() {
        try {
            writeFile();
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }

    static void writeFile() throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE))) {
            for (Student s : students.values()) {
                out.println(s.roll + "," + s.name + "," + s.dept);
            }
        }
    }

    static void load() {
        try (BufferedReader in = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split(",");
                int roll = Integer.parseInt(p[0]);
                students.put(roll, new Student(roll, p[1], p[2]));
            }
        } catch (FileNotFoundException e) {
           
        } catch (IOException e) {
            System.out.println("Could not load: " + e.getMessage());
        }
    }
}
