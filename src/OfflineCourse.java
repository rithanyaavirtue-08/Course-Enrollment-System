public class OfflineCourse extends Course implements OfflineCourseInterface {
    private Student student;
    OfflineCourse(String courseId,int fee){//parameter Constructor
        this.setCourseId(courseId);
        this.setFee(fee);
    }


}
