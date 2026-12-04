public class MethodDemo {

    // Method with return value
    public static int add(int a, int b) {
        return a + b;
    }

    // Void method
    public static void greet() {
        System.out.println("Welcome to Java!");
    }

    // Method to find the largest number
    public static int largest(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    // Method overloading
    public static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        int result = add(10, 20);
        System.out.println("Sum: " + result);

        greet();

        int big = largest(45, 30);
        System.out.println("Largest number: " + big);

        double answer = add(5.5, 2.5);
        System.out.println("Decimal sum: " + answer);
    }
}
