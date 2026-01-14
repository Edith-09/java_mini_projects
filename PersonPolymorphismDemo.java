public class PersonPolymorphismDemo {
    public static void main(String[] args) {
        // Create an array of Person objects, storing instances of subclasses
        Person[] people = new Person[4];
        people[0] = new Student("Alice", "123 Main St", "Computer Science", 2024, 12000.0);
        people[1] = new Instructor("Dr. Smith", "456 Oak Ave", "Computer Science", 75000.0);
        people[2] = new Student("Bob", "789 Pine Ln", "Biology", 2025, 11500.0);
        people[3] = new Instructor("Dr. Jones", "101 Maple Rd", "Physics", 80000.0);

        // Iterate through the array and call the overridden 'introduce' method
        for (Person person : people) {
            person.introduce(); // Polymorphic method call
            System.out.println("---");
        }
    }
}

// Base class
class Person {
    private String name;
    private String address;

    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    // Method to be overridden in subclasses
    public void introduce() {
        System.out.println("My name is " + name + " and I live at " + address + ".");
    }
}

// Subclass Student
class Student extends Person {
    private String program;
    private int year;
    private double fees;

    public Student(String name, String address, String program, int year, double fees) {
        super(name, address); // Call the superclass constructor
        this.program = program;
        this.year = year;
        this.fees = fees;
    }

    // Override the introduce method to provide a specific implementation
    @Override
    public void introduce() {
        super.introduce(); // Optional: call the base class method
        System.out.println("I am a student in the " + program + " program, year " + year + ", and my fees are $" + fees + ".");
    }
}

// Subclass Instructor
class Instructor extends Person {
    private String department;
    private double salary;

    public Instructor(String name, String address, String department, double salary) {
        super(name, address); // Call the superclass constructor
        this.department = department;
        this.salary = salary;
    }

    // Override the introduce method to provide a specific implementation
    @Override
    public void introduce() {
        super.introduce(); // Optional: call the base class method
        System.out.println("I am an instructor in the " + department + " department with a salary of $" + salary + ".");
    }
}
