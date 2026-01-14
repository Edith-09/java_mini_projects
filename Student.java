public class Student {
    // Private data
    private String name;
    private int id;
    private double grade;

    // Constructor
    public Student(String name, int id, double grade) {
        this.name = name;
        this.id = id;
        setGrade(grade); // Use setter to enforce validation immediately
    }

    // Compact Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getGrade() { return grade; }
    public void setGrade(double grade) {
        // concise validation logic
        if (grade >= 0 && grade <= 100) this.grade = grade;
        else System.out.println("Invalid grade ignored: " + grade);
    }

    // Main method inside the same class
    public static void main(String[] args) {
        Student s = new Student("Alice", 101, 85.5);

        System.out.println("Original: " + s.getName() + " | Grade: " + s.getGrade());

        s.setGrade(150); // Invalid: prints error, keeps old grade
        s.setGrade(95.0); // Valid: updates grade

        System.out.println("Updated:  " + s.getName() + " | Grade: " + s.getGrade());
    }
}