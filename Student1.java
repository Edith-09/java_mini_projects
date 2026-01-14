class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    void checkResult() {
        if (marks >= 50) {
            System.out.println(name + " passed");
        } else {
            System.out.println(name + " failed");
        }
    }
}

public class Student1 {
     public static void main(String[] args) {
        Student s = new Student("Edith", 65);
        s.checkResult();
    }
}
