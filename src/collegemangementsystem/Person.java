
package collegemangementsystem;
public abstract class Person {
    /// attributes
    private String name;
    private String ID;
    private int age;

    public Person(String name, String ID, int age) {
        this.name = name;
        this.ID = ID;
        this.age = age;
    }
    //// getter for private method
    public String getName() {
        return name;
    }

    public String getID() {
        return ID;
    }

    public int getAge() {
        return age;
    }
    
    /// abstract method : display details
 public abstract void displayDetails();
}
