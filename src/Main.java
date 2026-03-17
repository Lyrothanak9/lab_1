import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* * Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = input.nextInt();

        System.out.print("Enter b: ");
        int b = input.nextInt();

        System.out.println("Sum = " + sum(a, b));
        System.out.println("Minus = " + minus(a, b));
        System.out.println("Multiply = " + multiply(a, b));
        System.out.println("Divide = " + divide(a, b));
        System.out.println("Modulo = " + modulo(a, b));

        input.close(); */

        Arithmetic ar = new Arithmetic();
        Trigonometry tri = new Trigonometry();

        System.out.println("Sum = " + ar.sum(5, 3));
        System.out.println("Sin(90°) = " + tri.sind(90));
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static double divide (int a, int b) {
        return (double) a / b;
    }

    public static int minus (int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int modulo(int a, int b) {
        return a / b;
    }
}