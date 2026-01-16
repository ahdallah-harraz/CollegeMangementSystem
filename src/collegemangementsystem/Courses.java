/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collegemangementsystem;

/**
 *
 * @author noura
 */
public class Courses {
    private String CourseID;
    private String CourseName;
    private int CreditHours;

    public Courses(String CourseName,String CourseID, int CreditHours) {
        this.CourseID = CourseID;
        this.CourseName = CourseName;
        this.CreditHours = CreditHours;
    }

    public String getCourseID() {
        return CourseID;
    }

    public String getCourseName() {
        return CourseName;
    }
    
    public void displayCourseDetails(){
         System.out.println("Course Details : ");
         System.out.println(" Name >> "+CourseName);
         System.out.println(" ID >> "+CourseID);
         System.out.println(" CreditHours >> "+CreditHours);     
         System.out.println("---------------------------");

    }
}
