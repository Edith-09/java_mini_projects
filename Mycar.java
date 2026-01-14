class Mycar1{
    String brand;
    int year;
    double price;

    Mycar1(String b,int y,double p){
        this.brand =b;
        this.year=y;
        this.price=p;

    }
    public void carEngine(){
        
        System.out.println("The " + this.brand + " has a powerful engine.");
    }

}
public class Mycar{
    public static void main(String[] args) {
        Mycar1 car1 = new Mycar1("Toyota", 2020, 25000.0);
        Mycar1 car2 = new Mycar1("Honda", 2019, 23000.0);
        car1.carEngine();
        car2.carEngine();
    }
}


