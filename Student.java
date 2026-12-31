public class Student extends User {
    private int maxCredit;

    public Student(String id, String name, String email, String password, int maxCredit) {
        super(id, name, email, password);
        this.maxCredit = maxCredit;
    }

    public int getMaxCredit() { return maxCredit; }

    @Override
    public void displayDashboard() {
        System.out.println("\n=== STUDENT PROFILE ===");
        System.out.println("ID         : " + getId());
        System.out.println("Name       : " + getName());
        System.out.println("Email      : " + getEmail());
        System.out.println("Max Credit : " + maxCredit);
    }
}
