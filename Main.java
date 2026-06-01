import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        // Automatically load existing students on startup
        manager.loadStudents();

        int choice;

        do {
            System.out.println("\n===== STUDENT PROFILE MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Total Students");
            System.out.println("7. Average CGPA");
            System.out.println("8. Highest CGPA");
            System.out.println("9. Lowest CGPA");
            System.out.println("10. Topper Details");
            System.out.println("11. Exit");
            System.out.print("Enter Choice: ");

            // Read the integer option
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // Clear scanner buffer

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();

                    manager.addStudent(new Student(id, name, cgpa));
                    break;

                case 2:
                    manager.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();
                    manager.searchStudent(searchId);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine(); // Clear scanner buffer

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New CGPA: ");
                    double newCgpa = sc.nextDouble();

                    manager.updateStudent(updateId, newName, newCgpa);
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();
                    manager.deleteStudent(deleteId);
                    break;

                case 6:
                    manager.totalStudents();
                    break;

                case 7:
                    manager.averageCGPA();
                    break;

                case 8:
                    manager.highestCGPA();
                    break;

                case 9:
                    manager.lowestCGPA();
                    break;

                case 10:
                    manager.topperDetails();
                    break;

                case 11:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice. Please enter a number between 1 and 11.");
            }

        } while (choice != 11);

        sc.close();
    }
}
