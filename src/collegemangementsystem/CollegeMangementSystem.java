
package collegemangementsystem;
import java.util.*;
public class CollegeMangementSystem {
    //// make them global & constant (static)
private static ArrayList<Student> Students = new ArrayList<>();
private static ArrayList<Teacher> Teachers = new ArrayList<>();
private static ArrayList<Staff> StaffMember = new ArrayList<>();;
private static ArrayList<Courses> courses = new ArrayList<>();
static final String RESET = "\u001B[0m"; 
static final String RED = "\u001B[31m";
static final String GREEN = "\u001B[32m";



    public static void AddStudent(Scanner Scan){
        System.out.print("Enter Student Name -> ");
        String name = Scan.nextLine();
        name = Scan.nextLine();
        System.out.print("Enter Student ID -> ");
        String ID = Scan.nextLine();
        System.out.print("Enter Student Age -> ");
        int age = Scan.nextInt();
        Scan.nextLine();
        System.out.print("Enter Student Department -> ");
        String department = Scan.nextLine();
        Students.add(new Student(name, ID, age, department));
        System.out.println(GREEN+"Student{Name: ["+ name +" -"+ ID +"]"+", Age : "+ age + " Added Successfully"+'}'+RESET);
    }
    public static void AddTeacher(Scanner Scan){
        System.out.print("Enter Teacher Name -> ");
        String name = Scan.nextLine();
        name = Scan.nextLine();
        System.out.print("Enter Teacher ID -> ");
        String ID = Scan.nextLine();
        System.out.print("Enter Teacher Age -> ");
        int age = Scan.nextInt();
        Scan.nextLine();
        System.out.print("Enter Teacher Subject -> ");
        String Subject = Scan.nextLine();
        System.out.print("Enter Teacher Salary -> ");
        double salary = Scan.nextDouble();
        Teachers.add(new Teacher(name, ID, age, Subject, salary));
        System.out.println(GREEN+"Teacher {Name:["+ name +" -"+ ID +"]"+", Age : "+ age +", Subject : "+Subject+", Salary : " + salary +" Added Successfully"+'}'+RESET);
    }
     public static void AddStaff(Scanner Scan){
        System.out.print("Enter Staff Name -> ");
        String name = Scan.nextLine();
        name = Scan.nextLine();
        System.out.print("Enter Staff ID -> ");
        String ID = Scan.nextLine();
        System.out.print("Enter Staff Member Age -> ");
        int age = Scan.nextInt();
        Scan.nextLine();
        System.out.print("Enter Staff Member Role -> ");
        String role = Scan.nextLine();
        System.out.print("Enter Staff Member Salary -> ");
        double salary = Scan.nextDouble();
        StaffMember.add(new Staff(name, ID, age, role, salary));
        System.out.println(GREEN+"Staff Member {Name:["+ name +" -"+ ID +"]"+", Age : "+ age +", Role : "+role+", Salary : " + salary +" Added Successfully"+'}'+RESET);
    }
     public static void AddCourse(Scanner Scan){
        System.out.print("Enter Course Name -> ");
        String name = Scan.nextLine();
        name = Scan.nextLine();
        System.out.print("Enter Course ID -> ");
        String ID = Scan.nextLine();
        System.out.print("Enter Course CreditHours -> ");
        int CreditHours = Scan.nextInt();
        courses.add(new Courses(name, ID, CreditHours));
        System.out.println(GREEN+"Course {Name:["+ name +"-"+ ID +"]"+", Credit Hours : "+ CreditHours +" Added Successfully"+'}'+RESET);
    }

        public static void AssignCourseToStudent(Scanner Scan){
         System.out.print("Enter Student ID To Search-> ");
         String StudentID = Scan.nextLine();
         StudentID = Scan.nextLine();
         System.out.print("Enter Course ID To Search -> ");
         String CourseID = Scan.nextLine();
         /// set object from class student & courses Default to null
         Student student = null;
         for(Student student1 :Students){
            if(student1.getID().equals(StudentID)) {
                student = student1;
            break;
         
            }
         }
         Courses course = null;
         for(Courses course1 : courses){
             if(course1.getCourseID().equals(CourseID)){
                 course = course1;
             break;
         }
     }
         if(student != null && course != null){
             // add course in the array list of student enrolled courses
             student.addCourse(course);
             System.out.println(GREEN+"Course Assigned Successfully to student ["+student.getName()+"-"+student.getID()+']'+RESET);
         }else{
             if(student == null){
                 System.out.println(RED+"Student Not Found, please Try another ID"+RESET);
             }
         }if(course == null){
             System.out.println(RED+"course Not Found, please Try another ID"+RESET);
         }
        } public static void AssignCourseToTeacher(Scanner Scan){
         System.out.print("Enter Teacher ID To Search-> ");
         String TeacherID = Scan.nextLine();
         TeacherID = Scan.nextLine();
         System.out.print("Enter Course ID To Search -> ");
         String CourseID = Scan.nextLine();
         /// set object from class Teacher & courses Default to null
         Teacher teacher = null;
         for(Teacher teacher1 :Teachers){
            if(teacher1.getID().equals(TeacherID)) {
                teacher = teacher1;
            break;
         
            }
         }
         Courses course = null;
         for(Courses course1 : courses){
             if(course1.getCourseID().equals(CourseID)){
                 course = course1;
             break;
         }
     }
         if(teacher != null && course != null){
             // add course in the array list of student enrolled courses
             teacher.addCourse(course);
             System.out.println(GREEN+"Course Assigned Successfully to teacher ["+teacher.getName()+"-"+teacher.getID()+']'+RESET);
         }else{
             if(teacher == null){
                 System.out.println(RED+"teacher Not Found, please Try another ID"+RESET);
             }
         }if(course == null){
             System.out.println(RED+"course Not Found, please Try another ID"+RESET);
         }
        }
     public static void ViewStudents(){
     if(Students.isEmpty()){ /// if there is no value in the ArrayList
         System.out.println(RED+"There Are No students"+RESET);
     }else{
         for(Student student : Students){
                  student.displayDetails();
         }
     }
     }
     public static void ViewTeachers(){
     if(Teachers.isEmpty()){ /// if there is no value in the ArrayList
         System.out.println(RED+"There Are No Teachers"+RESET);
     }else{
         for(Teacher teacher : Teachers){
                  teacher.displayDetails();
         }
     }
 }
     public static void ViewStaff(){
     if(StaffMember.isEmpty()){ /// if there is no value in the ArrayList
         System.out.println(RED+"There Are No Staff Member"+RESET);
     }else{
         for(Staff staff : StaffMember){
                  staff.displayDetails();
         }
     }
 }
     public static void ViewCourses(){
     if(courses.isEmpty()){ /// if there is no value in the ArrayList
         System.out.println(RED+"There Are No Courses"+RESET);
     }else{
         for(Courses course : courses){
                  course.displayCourseDetails();
         }
     }
 }
     public static void StudentEnrollments(Scanner Scan){
         System.out.print("Enter student ID to view Enrollments -> ");
         String StudentID = Scan.nextLine();
         StudentID = Scan.nextLine();
         Student student = null;
         for(Student student1 : Students){
         if(student1.getID().equals(StudentID)) {
                student = student1;
                break;
         }
 }
         if (student != null) {
        System.out.println(GREEN+"Student Info: Name [" + student.getName() + "-" + student.getID() + ']'+RESET);

 if (student.getEnrolledCourses().isEmpty()) {
            System.out.println(RED+"No Courses Enrolled"+RESET);
        } else {

  for (Courses course : student.getEnrolledCourses()) {
                course.displayCourseDetails();
            }
        }
    } else {
        System.out.println(RED+"Student Not Found, please try another ID"+RESET);
     }
     }

    public static void main(String[] args) {
        final String PURPLE = "\u001B[35m";
        Scanner Scan = new Scanner(System.in);
            System.out.println(PURPLE+"                                                          Welcome to the Advanced College Management System");

        int option;
        do{
            System.out.println("1) Add New Student ");
            System.out.println("2) Add New Teacher ");
            System.out.println("3) Add New Staff Member ");
            System.out.println("4) Add New Course ");
            System.out.println("5) Assign Course to Student ");
            System.out.println("6) Assign Course to Teacher ");
            System.out.println("7) View All Students ");
            System.out.println("8) View All Teachers ");
            System.out.println("9) View All Staff Members ");
            System.out.println("10) View All Courses ");
            System.out.println("11) View Student Enrollments ");
            System.out.println("12) Exit ");
            System.out.print("Enter Your Option -> ");
            option = Scan.nextInt();
             switch(option){
                 case 1:
                     AddStudent(Scan);
                     break;
                      case 2:
                     AddTeacher(Scan);
                     break;
                      case 3:
                     AddStaff(Scan);
                     break;
                      case 4:
                     AddCourse(Scan);
                     break;
                      case 5:
                     AssignCourseToStudent(Scan);
                     break;
                      case 6:
                     AssignCourseToTeacher(Scan);
                     break;
                      case 7:
                     ViewStudents();
                     break;
                      case 8:
                     ViewTeachers();
                     break;
                      case 9:
                     ViewStaff();
                     break;
                      case 10:
                     ViewCourses();
                     break;
                      case 11:
                     StudentEnrollments(Scan);
                     break;
                      case 12:
                     System.out.println(RED+"Exiting."+RESET);
                     break;
                      default : System.out.println(RED+"Invalid Option, Please try Again"+RESET);
             }
        }
        while(option!=12);
    }
    

        
        
    }

