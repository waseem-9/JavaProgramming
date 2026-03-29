package FlowControl;
import java.util.Scanner;

public class SwitchExample5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Month (e.g., jan, feb, mar):");
        String month = sc.next().toLowerCase(); // convert to lowercase for consistency

        switch (month) {
            case "jan": case "mar": case "may": case "jul": case "aug": case "oct": case "dec":
                System.out.println("31 days");
                break;
            case "apr": case "jun": case "sep": case "nov":
                System.out.println("30 days");
                break;
            case "feb":
                System.out.println("28 days (29 in Leap year)");
                break;
            default:
                System.out.println("Invalid Month");
        }

        sc.close();
    }
}
