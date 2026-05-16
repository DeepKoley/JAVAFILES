import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter 1st Number into a: ");
            int a = sc.nextInt();

            System.out.println("Enter 2nd Number into b: ");
            int b = sc.nextInt();

            System.out.println("Choose the operation: (+,-,*,/,%)");
            char opt = sc.next().charAt(0);

            // Modern switch expression
            int result = switch (opt) {
                case '+' -> a + b;
                case '-' -> a - b;
                case '*' -> a * b;
                case '/' -> {
                    if (b != 0)
                        yield a / b;
                    else {
                        System.out.println("Error: Division by zero!");
                        yield 0;
                    }
                }
                case '%' -> {
                    if (b != 0)
                        yield a % b;
                    else {
                        System.out.println("Error: Modulus by zero!");
                        yield 0;
                    }
                }
                default -> {
                    System.out.println("Invalid operation!");
                    yield 0;
                }
            };

            System.out.println("Result: " + result);
        }
    }
}
