class Car2{
    String brand;
    int year;
    double price;

    Car2(String b,int y,double p){
        this.brand =b;
        this.year=y;
        this.price=p;

    }

}
public class Car{
    public static void main(String[] args) {
        Mycar car1 = new Mycar("Toyota", 2020, 25000.0);
        Mycar car3 = new Mycar("Honda", 2019, 23000.0);
        System.out.println(car3.brand + "is the best");
    }
}

