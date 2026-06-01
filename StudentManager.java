import java.util.*;
import java.io.*;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Load students from CSV
    public void loadStudents() {
        try {
            File file = new File("students.csv");

            if (!file.exists()) {
                System.out.println("students.csv not found");
                return;
            }

            // Clear existing list to prevent duplicates if reloaded
            students.clear(); 

            try (Scanner fileScanner = new Scanner(file)) {
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine().trim();
                    
                    // Skip empty rows in the CSV
                    if (line.isEmpty()) {
                        continue;
                    }

                    String[] data = line.split(",");
                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    double cgpa = Double.parseDouble(data[2].trim());

                    students.add(new Student(id, name, cgpa));
                }
            }

            System.out.println(students.size() + " students loaded successfully");

        } catch (Exception e) {
            System.out.println("Error reading CSV file");
            e.printStackTrace();
        }
    }

    // Save students to CSV
    public void saveStudents() {
        // Using try-with-resources to automatically close file handlers
        try (PrintWriter pw = new PrintWriter(new FileWriter("students.csv"))) {
            for (Student s : students) {
                pw.println(s.getId() + "," + s.getName() + "," + s.getCgpa());
            }
        } catch (Exception e) {
            System.out.println("Error Saving CSV");
        }
    }

    // Add Student
    public void addStudent(Student s) {
        students.add(s);
        saveStudents();
        System.out.println("Student Added Successfully");
    }

    // Display Students
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        System.out.println("\n------------------------------------");
        System.out.printf("%-6s %-18s %-6s\n", "ID", "NAME", "CGPA");
        System.out.println("------------------------------------");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Search Student
    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("\nStudent Found");
                System.out.println(s);
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    // Update Student
    public void updateStudent(int id, String newName, double newCgpa) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(newName);
                s.setCgpa(newCgpa);
                saveStudents();
                System.out.println("Student Updated Successfully");
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    // Delete Student
    public void deleteStudent(int id) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getId() == id) {
                iterator.remove();
                saveStudents();
                System.out.println("Student Deleted Successfully");
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    // Total Students
    public void totalStudents() {
        System.out.println("\nTotal Students : " + students.size());
    }

    // Average CGPA
    public void averageCGPA() {
        if (students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        double sum = 0;
        for (Student s : students) {
            sum += s.getCgpa();
        }

        double average = sum / students.size();
        System.out.printf("\nAverage CGPA : %.2f\n", average);
    }

    // Highest CGPA
    public void highestCGPA() {
        if (students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        double maxCgpa = students.get(0).getCgpa();
        for (Student s : students) {
            if (s.getCgpa() > maxCgpa) {
                maxCgpa = s.getCgpa();
            }
        }
        System.out.println("\nHighest CGPA : " + maxCgpa);
    }

    // Lowest CGPA
    public void lowestCGPA() {
        if (students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        double minCgpa = students.get(0).getCgpa();
        for (Student s : students) {
            if (s.getCgpa() < minCgpa) {
                minCgpa = s.getCgpa();
            }
        }
        System.out.println("\nLowest CGPA : " + minCgpa);
    }

    // Topper Details
    public void topperDetails() {
        if (students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        Student topper = students.get(0);
        for (Student s : students) {
            if (s.getCgpa() > topper.getCgpa()) {
                topper = s;
            }
        }

        System.out.println("\n===== TOPPER DETAILS =====");
        System.out.println(topper);
    }
}
