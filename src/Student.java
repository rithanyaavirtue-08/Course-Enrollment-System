public class Student implements StudentInterface {
    private int duration;//user
    private String courseType;//user
    private CourseInterface onlinecourse;
    private CourseInterface offlinecourse;

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getCourseType() {
        return courseType;
    }

    public void setCourseType(String courseType) {
        this.courseType = courseType;
    }


    Student(String courseType, int duration) {
        this.courseType = courseType;
        this.duration = duration;
    }

    Student() {

    }

    @Override
    public CourseInterface getOnlinecourse() {
        return onlinecourse;
    }

    public void setOnlinecourse(CourseInterface onlinecourse) {
        this.onlinecourse = onlinecourse;
    }

    @Override
    public CourseInterface getOfflinecourse() {
        return offlinecourse;
    }

    public void setOfflinecourse(CourseInterface offlinecourse) {
        this.offlinecourse = offlinecourse;
    }
}



