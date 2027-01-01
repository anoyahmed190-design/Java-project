public class CourseRegistration {
    String id;
    String name;
    String email;
    String password;
    String[] courses = new String[10];
    int count;
    public CourseRegistration(String id, String name) {
        this.id = id;
        this.name = name;
        this.count = 0;
    }
    public void registerStudent(String email, String password) {
        this.email = email;
        this.password = password;

        System.out.println("Student Registration Successful!");
    }
    public void registerCourse(String course) {
        for (int i = 0; i < this.count; i++) {
            if (this.courses[i].equals(course)) {
                System.out.println("Already Registered!");
                return;
            }
        }
        if (this.count < 10) {
            this.courses[this.count] = course;
            this.count++;
            System.out.println("Course Registered Successfully!");
        } else {
            System.out.println("Course List is Full!");
        }
    }
    public void dropCourse(String course) {
        for (int i = 0; i < this.count; i++) {
            if (this.courses[i].equals(course)) {
                for (int j = i; j < this.count - 1; j++) {
                    this.courses[j] = this.courses[j + 1];
                }
                this.count--;
                System.out.println("Course Dropped Successfully!");
                return;
            }
        }
        System.out.println("Course Not Found!");
    }
}
