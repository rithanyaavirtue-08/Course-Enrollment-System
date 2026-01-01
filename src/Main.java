
import java.math.BigInteger;
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        //first creating obj to interact with classes
        StudentInterface student1=new Student("Online",3);

        // this the implementation for geting the data from the user in the terminal
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Course Type:");
        String intCourseType =sc.nextLine();
        System.out.println("Enter the Duration:");
        BigInteger intDuration=new BigInteger(sc.nextLine());


        StudentInterface student2=new Student();
        student2.setCourseType(intCourseType);
        student2.setDuration(intDuration.intValue());



        if (student1.getCourseType().equals("Online")){
            CourseInterface online=new OnlineCourse("OC.432",1000);
            System.out.println("Student 1:");
            online.setStudent(student1);
            student1.setOnlinecourse(online);
            online.enroll();
            online.Enrollment();
            System.out.println("CourseId:"+student1.getOnlinecourse().getCourseId());

        }
        else{
            CourseInterface offline=new OfflineCourse("FC.14",1000);
            System.out.println("Student 1:");
            offline.setStudent(student1);
            student1. setOfflinecourse(offline);
            offline.enroll();
            offline.Enrollment();
            System.out.println("CourseId:"+student1.getOfflinecourse().getCourseId());

        }

        if (student2.getCourseType().equals("Online")){
            CourseInterface online=new OnlineCourse("OC.423",1000);
            System.out.println("Student 2:");
            online.setStudent(student2);
            student2.setOnlinecourse(online);
            online.enroll();
            online.Enrollment();
            System.out.println("CourseId:"+student2.getOnlinecourse().getCourseId());


        }
        else{
            CourseInterface offline=new OfflineCourse("FC.14",2000);
            System.out.println("Student 2");
            offline.setStudent(student2);
            student2. setOfflinecourse(offline);
            offline.enroll();
            offline.Enrollment();
            System.out.println("CourseId:"+student2.getOfflinecourse());

        }



    }
}