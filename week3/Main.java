import mymath.Arithmetic;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Arithmetic ar = new Arithmetic();

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Addition = " + ar.add(a, b));
        System.out.println("Subtraction = " + ar.sub(a, b));
        System.out.println("Multiplication = " + ar.mul(a, b));
        System.out.println("Division = " + ar.div(a, b));
    }
}
