public class Course{
    
    private String courseCode;
    private String title;
    private double credit;
    private String instructor;

    public Course(String courseCode,String title,double credit,String instructor){
        
        this.courseCode=courseCode;
        this.title=title;
        this.credit=credit;
        this.instructor=instructor;
        
    }
    public String getCourseCode(){
        
        return courseCode;
    }
    public String getTitle(){
        
        return title;
    }

    public double getCredit(){
        
        return credit;
    }
    public String getInstructor(){
        
        return instructor;
    }
    public void displayCourse(){
        System.out.println(courseCode + " - " + title + " (" + credit + " credits) - " + instructor);
    }
}
