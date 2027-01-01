public abstract class User {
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

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }

    public boolean isValidPassword(String inputPassword) {
        return this.password != null && this.password.equals(inputPassword);
    }

    public void checkPassword(String inputPassword) {
        if (isValidPassword(inputPassword)) {
            System.out.println("Password Right");
        } else {
            System.out.println("Password Wrong");
        }
    }

    public abstract void displayDashboard();
}
