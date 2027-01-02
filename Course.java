public class Course {
    private String courseId;
    private String courseName;
    private double credit;
    private int totalSeats;
    private int availableSeats;

    public Course(String courseId, String courseName, double credit, int totalSeats) {
        this.courseId=courseId;
        this.courseName=courseName;
        this.credit=credit;
        this.totalSeats=totalSeats;
        this.availableSeats=totalSeats;
    }

    public boolean checkSeats(){
        return availableSeats > 0;
    }

    public boolean bookSeat(){
        if (availableSeats > 0){
            availableSeats--;
            return true;
    
       }
        return false;
    }

    
    public String getCourseId(){
        return courseId;
    
    }

    public String getCourseName() {
        return courseName;
    }

    public double getCredit() {
        return credit;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}
