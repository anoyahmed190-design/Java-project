public abstract class User {
    private String userId;
    private String userName;
    private String userEmail;
    private String userPassword;

    public User(String userId, String userName, String userEmail, String userPassword) {
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.userPassword = userPassword;
    }

    public String getUserId() { return userId; }
    public String getName() { return userName; }
    public String getUserEmail() { return userEmail; }
    public String getUserPassword() { return userPassword; }

    public void setUserName(String userName) { this.userName = userName; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public void setUserPassword(String userPassword) { this.userPassword = userPassword; }

    public boolean isValidPassword(String inputPassword) {
        return this.userPassword != null && this.userPassword.equals(inputPassword);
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
