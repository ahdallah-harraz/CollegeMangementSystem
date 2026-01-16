/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collegemangementsystem;

/**
 *
 * @author noura
 */
public class Staff extends Person implements Payable {
    private String role;
    private double salary;

    public Staff(String name, String ID, int age,String role, double salary) {
        super(name, ID, age);
        this.role = role;
        this.salary = salary;
    }
    @Override
    public double calculateSalary(){
        return salary;
    }
     @Override
     public void displayDetails(){
         System.out.println("Staff Details >> ");
         System.out.println(" Name >> "+getName());
         System.out.println(" ID >> "+getID());
         System.out.println(" Age >> "+getAge());
         System.out.println(" Role >> "+role);
         System.out.println(" Salary >> "+salary);
         System.out.println("---------------------------");

     }

}
