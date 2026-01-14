class Student1{
    private String name;
    private int id;
    private int grade;

    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
    public int getGrade(){
        return grade;
    }
    public void setId(int id){
        this.id=id;    }
    public void setName(String name){
        this.name=name;

    }
    public void setGrade(int grade){
        this.grade=grade;
    }

}
public class Student3 {
    public static void main(String[] args) {
        Student1 s=new Student1();
        s.setName("Edith");
        s.setId(56);
        s.setGrade(85);
        System.out.println(s.getName() +" "+"of reg "+" "+ s.getId() +" "+ "has scored " +s.getGrade());
    }
}
    

