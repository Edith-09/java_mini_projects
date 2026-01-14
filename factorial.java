public class factorial {
    public static void main(String[] args) {
        int number = 6; 
        int factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial *= i; // Multiply factorial by i
        }

        System.out.println("Factorial of " + number + " is: " + factorial);
    }
    
}
