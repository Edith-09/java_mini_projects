public class Constructor {
   
    public static void main(String[] args) {
        Mycar car1 = new Mycar("Toyota", 2020, 25000.0);
        Mycar car2 = new Mycar("Honda", 2019, 23000.0);
        System.out.println(car1.brand + "is the best");
        car2.carEngine();
    }
}

