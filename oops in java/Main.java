import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Scanner object for taking input
        Scanner sc = new Scanner(System.in);

        // Taking first number
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        // Taking second number
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Calculating sum
        int sum = num1 + num2;

        // Displaying result
        System.out.println("Sum = " + sum);

        sc.close();
    }
}