
package Week_2_Workshop;

// First class (Parent)
class Person {

    public void displayInfo() {
        System.out.println("This is a Person.");
    }
}

// Second class (Child of Person)
class Employee extends Person {

    public void displayRole() {
        System.out.println("Role: Employee");
    }
}

// Third class (Child of Employee)
class Manager extends Employee {

    public void displayDepartment() {
        System.out.println("Department: Management");
    }
}

// Main class
public class qn2 {

    public static void main(String[] args) {

        // Creating an object of Manager class
        Manager obj = new Manager();

        // Calling all three methods
        obj.displayInfo();
        obj.displayRole();
        obj.displayDepartment();
    }
}
