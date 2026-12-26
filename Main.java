import java.util.*;

abstract class User {
    private String id;
    private String name;
    private String email;
    private String password;

    public User(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void checkPassword(String inputPassword) {
        if (this.password != null && this.password.equals(inputPassword)) {
            System.out.println("Password Right");
        } else {
            System.out.println("Password Wrong");
        }
    }

    public abstract void displayDashboard();
}

class Student extends User {
    private int maxCredit;

    public Student(String id, String name, String email, String password, int maxCredit) {
        super(id, name, email, password);
        this.maxCredit = maxCredit;
    }

    public int getMaxCredit() {
        return maxCredit;
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n=== STUDENT PROFILE ===");
        System.out.println("ID         : " + getId());
        System.out.println("Name       : " + getName());
        System.out.println("Email      : " + getEmail());
        System.out.println("Max Credit : " + maxCredit);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Student> registeredUsers = new HashMap<>();

        while (true) {
            System.out.println("\n1. Registration  2. Login  3. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("ID: ");
                String id = sc.next();
                System.out.print("Name: ");
                String name = sc.next();
                System.out.print("Email: ");
                String email = sc.next();
                System.out.print("Password: ");
                String password = sc.next();
                System.out.print("Max Credit: ");
                int maxCredit = sc.nextInt();

                if (registeredUsers.containsKey(id)) {
                    System.out.println("Already registered with this ID!");
                } else {
                    registeredUsers.put(id, new Student(id, name, email, password, maxCredit));
                    System.out.println("Registration Successful for: " + name);
                }

            } else if (choice == 2) {
                System.out.print("Enter Student ID: ");
                String id = sc.next();
                System.out.print("Enter Password: ");
                String password = sc.next();

                if (!registeredUsers.containsKey(id)) {
                    System.out.println("Not registered! Please register first.");
                } else {
                    Student s = registeredUsers.get(id);
                    if (s.getPassword().equals(password)) {
                        System.out.println("Password Right");
                        System.out.println("Login Successful!");
                        s.displayDashboard();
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