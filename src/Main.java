import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("   COMPLEX NUMBER OPERATION SYSTEM");
        System.out.println("==================================");

        System.out.print("Enter real part of first number: ");
        double real1 = sc.nextDouble();
        System.out.print("Enter imaginary part of first number: ");
        double imaginary1 = sc.nextDouble();

        System.out.print("Enter real part of second number: ");
        double real2 = sc.nextDouble();
        System.out.print("Enter imaginary part of second number: ");
        double imaginary2 = sc.nextDouble();

        ComplexNumber first = new ComplexNumber(real1, imaginary1);
        ComplexNumber second = new ComplexNumber(real2, imaginary2);

        int choice;
        do {
            System.out.println("\\nFirst number : " + first);
            System.out.println("Second number: " + second);
            System.out.println("\\n1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Result: " + first.add(second));
                        break;
                    case 2:
                        System.out.println("Result: " + first.subtract(second));
                        break;
                    case 3:
                        System.out.println("Result: " + first.multiply(second));
                        break;
                    case 4:
                        System.out.println("Result: " + first.divide(second));
                        break;
                    case 5:
                        System.out.println("Thank you for using the system.");
                        break;
                    default:
                        System.out.println("Invalid choice. Select 1 to 5.");
                }
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 5);

        sc.close();
    }
}
