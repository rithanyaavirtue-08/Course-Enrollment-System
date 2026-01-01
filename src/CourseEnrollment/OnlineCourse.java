package CourseEnrollment;
public class OnlineCourse {
    private String courseId;
    private int fee;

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

    public void enroll(int duration){
        this.fee=duration*500;
    }
    public void Enrollment(int duration){
        System.out.println("Enrolled for" +duration +"months");
    }
}
