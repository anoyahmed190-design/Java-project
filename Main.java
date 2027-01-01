import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int count = 0;

        while (true) {
            System.out.println("\n1. Registration  2. Login  3. Exit");
            System.out.print("Choice: ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            if (choice == 1) {
                System.out.print("ID: ");
                String id = sc.nextLine().trim();

                System.out.print("Name: ");
                String name = sc.nextLine().trim();

                System.out.print("Email: ");
                String email = sc.nextLine().trim();

                System.out.print("Password: ");
                String password = sc.nextLine();

                System.out.print("Max Credit: ");
                int maxCredit = Integer.parseInt(sc.nextLine().trim());

                boolean exists = false;
                for (int i = 0; i < count; i++) {
                    if (students[i].getUserId().equals(id)) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    System.out.println("Already registered with this ID!");
                } else if (count < students.length) {
                    students[count] = new Student(id, name, email, password, maxCredit);
                    count++;
                    System.out.println("Registration Successful for: " + name);
                } else {
                    System.out.println("Student limit reached!");
                }

            } else if (choice == 2) {
                System.out.print("Enter Student ID: ");
                String id = sc.nextLine().trim();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                Student found = null;
                for (int i = 0; i < count; i++) {
                    if (students[i].getUserId().equals(id)) {
                        found = students[i];
                        break;
                    }
                }

                if (found == null) {
                    System.out.println("Not registered! Please register first.");
                } else {
                    if (found.isValidPassword(password)) {
                        System.out.println("Password Right");
                        System.out.println("Login Successful!");
                        found.displayDashboard();
                    } else {
                        System.out.println("Password Wrong");
                        System.out.println("Login Failed!");
                    }
                }

            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
