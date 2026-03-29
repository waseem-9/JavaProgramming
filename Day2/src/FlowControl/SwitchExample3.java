package FlowControl;
import java.util.*;

public class SwitchExample3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number");
        int a = sc.nextInt();

        System.out.println("Enter Second Number");
        int b = sc.nextInt();

        System.out.println("Enter Operator (+, -, *, /, %)");
        char operator = sc.next().charAt(0);

        // Switch Logic
        switch (operator) {
            case '+':
                System.out.println("Sum: " + (a + b));
                break;
            case '-':
                System.out.println("Subtract: " + (a - b));
                break;
            case '*':
                System.out.println("Multiply: " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Quotient: " + ((double)a / b));
                } else {
                    System.out.println("Error: Division by zero");
                }
                break;
            case '%':
                System.out.println("Remainder: " + (a % b));
                break;
            default:
                System.out.println("Invalid operator");
        }

        sc.close();
    }
}
