
public class Demo{
    public static void main(String[]args){
        Human obj=new Human();
        obj.setname("Edith");
        obj.setage(21);
        System.out.println(obj.getname() +" " +"is"  +" "+ obj.getage() + " "+ "years old.");
    }
}
// class Animal { void sound(){ System.out.println("Sound"); } }
// class Cat extends Animal { void sound(){ System.out.println("Meow"); }
// }
// class Cow extends Animal { void sound(){ System.out.println("Moo"); }
// }

// public class Demo {
// public static void main(String[] args) {
// Animal a;
// a = new Cat(); a.sound();
// a = new Cow(); a.sound();
// }
// }
