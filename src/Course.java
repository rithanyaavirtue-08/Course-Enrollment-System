public abstract class Course implements CourseInterface {
    private String courseId;
    private int fee;
    private StudentInterface student;

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public int getFee() {
        return fee;
    }

    public void setFee(int fee) {
        this.fee = fee;
    }

    public void enroll(){
        this.fee=student.getDuration()*this.fee;
        System.out.println(this.fee);
    }
    public void Enrollment(){
        System.out.println("Enrolled for " +student.getDuration() +" months");
    }
    public StudentInterface getStudent() {
        return this.student;
    }

    public void setStudent(StudentInterface student) {
        this.student = student;
    }

}
