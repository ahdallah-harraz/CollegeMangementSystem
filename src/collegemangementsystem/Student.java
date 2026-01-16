
package collegemangementsystem;
import java.util.*;

public class Student extends Person {
    // attributes
    private String department;
    private ArrayList<Courses>enrolledCourses;

    public Student(String name, String ID, int age, String department) {
        super(name, ID, age);
        this.department = department;
        this.enrolledCourses = new ArrayList<>();
    }

    public ArrayList<Courses> getEnrolledCourses() {
        return enrolledCourses;
    }
    /// method addcourse to add courses ----> create object from Courses 
    public void addCourse(Courses course){
        enrolledCourses.add(course);
    }
    /// method view courses to display Courses
    public void viewCourses(){
        System.out.println("--------------------------------");
        System.out.println("Student Registered Courses >> ");
        for(Courses course : enrolledCourses){
            course.displayCourseDetails();
        }
    }
    @Override
     public void displayDetails(){
         System.out.println("Student Details : ");
         System.out.println("Student Name >> "+getName());
         System.out.println("Student ID >> "+getID());
         System.out.println("Student Age >> "+getAge());
         System.out.println("Student Department >> "+ department);
         System.out.println("---------------------------");
     }

    
}
