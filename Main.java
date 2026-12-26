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

  public void checkPassword(String inputPassword) {
        if (this.password != null && this.password.equals(inputPassword)) {
            System.out.println("Password Right");
        } else {
            System.out.println("Password Wrong");
        }
    }

    public abstract void displayDashboard();
}

public class Main {
    public static void main(String[] args) {
     
      System.out.println("\n1. Registration  2. Login  3. Exit");
      System.out.print("Choice: ");
      Scanner sc = new Scanner(System.in);
      int choice = sc.nextInt();



       

    }
}