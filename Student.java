public class Student extends User {
    private int maxCredit;

    public Student(String id, String name, String email, String password, int maxCredit) {
        super(id, name, email, password);
        this.maxCredit = maxCredit;
    }

    public int getMaxCredit() {
        return maxCredit;
    }

    public void setMaxCredit(int maxCredit) {
        this.maxCredit = maxCredit;
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n=== STUDENT DASHBOARD ===");
        System.out.println("ID         : " + getUserId());
        System.out.println("Name       : " + getName());
        System.out.println("Email      : " + getUserEmail());
        System.out.println("Max Credit : " + maxCredit);
    }
}
