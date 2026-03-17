import java.util.Scanner;

public class ITECalculator {
    public static void main(String[] args) {
        // main function
        createMenu();
    }

    public static void createMenu() { // This is create menu function
        Scanner input = new Scanner(System.in);

        Arithmetic arithmetic = new Arithmetic();
        Trigonometry trigonometry = new Trigonometry();
        Bitwise bitwise = new Bitwise();

        System.out.println("===== MENU =====");
        System.out.println("1. Arithmetic");
        System.out.println("2. Trigonometry");
        System.out.println("3. Bitwise");
        System.out.print("Choose option: ");

        // we use all arithmetic, trigonometry, bitwise function to calculate number
        int choice = input.nextInt();

        switch (choice) {
            case 1: // Arithmetic part
                System.out.println("1. Sum");
                System.out.println("2. Minus");
                System.out.println("3. Multiply");
                System.out.println("4. Divide");
                System.out.println("5. Modulo");

                int op = input.nextInt();

                System.out.print("Enter a: ");
                int a = input.nextInt();
                System.out.print("Enter b: ");
                int b = input.nextInt();

                switch (op) {
                    case 1: System.out.println(arithmetic.sum(a,b)); break;
                    case 2: System.out.println(arithmetic.minus(a,b)); break;
                    case 3: System.out.println(arithmetic.multiply(a,b)); break;
                    case 4: System.out.println(arithmetic.divide(a,b)); break;
                    case 5: System.out.println(arithmetic.modulo(a,b)); break;
                    default: System.out.println("Invalid choice!");
                }
                break;
            case 2: // Trigonometry part
                System.out.println("=== Trigonometry Menu ===");
                System.out.println("1. Sin in Radian");
                System.out.println("2. Sin in Degree");
                System.out.println("3. Cos in Radian");
                System.out.println("4. Cos in Degree");
                System.out.println("5. Tan in Radian");
                System.out.println("6. Tan in Degree");
                System.out.print("Choose option: ");

                int tChoice = input.nextInt();

                switch (tChoice) {

                    case 1:
                        System.out.print("Enter radian: ");
                        float r1 = input.nextFloat();
                        System.out.println("Result = " + trigonometry.sin(r1));
                        break;

                    case 2:
                        System.out.print("Enter degree: ");
                        int d1 = input.nextInt();
                        System.out.println("Result = " + trigonometry.sind(d1));
                        break;

                    case 3:
                        System.out.print("Enter radian: ");
                        float r2 = input.nextFloat();
                        System.out.println("Result = " + trigonometry.cos(r2));
                        break;

                    case 4:
                        System.out.print("Enter degree: ");
                        int d2 = input.nextInt();
                        System.out.println("Result = " + trigonometry.cosd(d2));
                        break;

                    case 5:
                        System.out.print("Enter radian: ");
                        float r3 = input.nextFloat();
                        System.out.println("Result = " + trigonometry.tan(r3));
                        break;

                    case 6:
                        System.out.print("Enter degree: ");
                        int d3 = input.nextInt();
                        System.out.println("Result = " + trigonometry.tand(d3));
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
                break;
            case 3:
                System.out.println("=== Bitwise Menu ===");
                System.out.println("1. OR Operator");
                System.out.println("2. AND Operator");
                System.out.println("3. XOR Operator");
                System.out.println("4. Bitwise Inversion");
                System.out.println("5. Left Shift");
                System.out.println("6. Right Shift");
                System.out.print("Choose option: ");

                int bChoice = input.nextInt();

                switch (bChoice) {

                    case 1:
                        System.out.print("Enter a: ");
                        int a1 = input.nextInt();
                        System.out.print("Enter b: ");
                        int b1 = input.nextInt();
                        System.out.println("Result = " + bitwise.logicalOR(a1, b1));
                        break;

                    case 2:
                        System.out.print("Enter a: ");
                        int a2 = input.nextInt();
                        System.out.print("Enter b: ");
                        int b2 = input.nextInt();
                        System.out.println("Result = " + bitwise.logicalAND(a2, b2));
                        break;

                    case 3:
                        System.out.print("Enter a: ");
                        int a3 = input.nextInt();
                        System.out.print("Enter b: ");
                        int b3 = input.nextInt();
                        System.out.println("Result = " + bitwise.XOR(a3, b3));
                        break;

                    case 4:
                        System.out.print("Enter a: ");
                        int a4 = input.nextInt();
                        System.out.println("Result = " + bitwise.bitwiseInversion(a4));
                        break;

                    case 5:
                        System.out.print("Enter number: ");
                        int a5 = input.nextInt();
                        System.out.print("Enter shift: ");
                        int n1 = input.nextInt();
                        System.out.println("Result = " + bitwise.leftShift(a5, n1));
                        break;

                    case 6:
                        System.out.print("Enter number: ");
                        int a6 = input.nextInt();
                        System.out.print("Enter shift: ");
                        int n2 = input.nextInt();
                        System.out.println("Result = " + bitwise.rightShift(a6, n2));
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

                break;
        }
        input.close();
    }
}
