

class Student{
    String name;
    int age;
    

    public void readDetails(Scanner input){
        System.out.print("Enter name:");
        String name = input.nextLine();
        System.out.print("Enter age:");
        int age=input.nextInt();
        input.nextLine();
    }
    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

}


public class ScannerApp{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        Student s=new Student();
        s.readDetails(input);
        s.display();
    }
}