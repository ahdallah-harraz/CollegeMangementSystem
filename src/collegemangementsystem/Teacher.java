/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collegemangementsystem;
import java.util.*;
/**
 *
 * @author noura
 */
public class Teacher extends Person implements Payable {
    /// attributes
    private String Subjects;
    private double salary;
    private ArrayList<Courses>assignedCourses;

    public Teacher(String name, String ID, int age, String Subjects, double salary) {
        super(name, ID, age);
        this.Subjects = Subjects;
        this.salary = salary;
        this.assignedCourses = new ArrayList<>();
    }

    public ArrayList<Courses> getAssignedCourses() {
        return assignedCourses;
    }
    
    /// method addcourse to add courses ----> create object from Courses 
    public void addCourse(Courses course){
        assignedCourses.add(course);
    }
     /// method view courses to display Courses
    public void viewCourses(){
        System.out.println("----------------------");
        System.out.println("Teacher Assigned Courses >> ");
        for(Courses course : assignedCourses){
            course.displayCourseDetails();
        }
    }
    /// implement calc salary
    @Override
   public double calculateSalary(){
       return salary;
   }
    @Override
     public void displayDetails(){
         System.out.println("Teacher Details : ");
         System.out.println(" Name >> "+getName());
         System.out.println(" ID >> "+getID());
         System.out.println(" Age >> "+getAge());
         System.out.println(" Subject >> "+Subjects);
         System.out.println(" Salary >> "+salary);
         viewCourses();

     }
}
