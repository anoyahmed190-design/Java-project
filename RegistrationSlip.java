
abstract class RegistrationSlip {
    String slipId;
    String studentName;
    String courseName;
    double credit;
    RegistrationSlip(String slipId, String studentName, String courseName, double credit) {
        this.slipId = slipId;
        this.studentName = studentName;
        this.courseName = courseName;
        this.credit = credit;
 }
    abstract void showSlip();
}
class StudentRegistrationSlip extends RegistrationSlip {
    StudentRegistrationSlip(String slipId, String studentName, String courseName, double credit) {
        super(slipId, studentName, courseName, credit); 
  }
    @Override
    void showSlip() {
        System.out.println("===== Registration Slip =====");
        System.out.println("Slip ID: " + slipId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Course Name: " + courseName);
        System.out.println("Credit: " + credit);
        System.out.println("=============================");
    }
}
