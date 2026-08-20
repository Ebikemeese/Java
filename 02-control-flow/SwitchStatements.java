/**
 * W3Schools Java Tutorial: Java Switch Statements
 * Use switch statement to select one of many code blocks to be executed.
 */
public class SwitchStatements {
    public static void main(String[] args) {
        // 1. Basic Switch with Break and Default
        int day = 4;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Looking forward to the Weekend");
        }

        // 2. Multiple Cases sharing the same code
        int month = 2;
        switch (month) {
            case 12:
            case 1:
            case 2:
                System.out.println("Season: Winter");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Season: Spring");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Season: Summer");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Season: Autumn");
                break;
            default:
                System.out.println("Invalid month");
        }

        // 3. Switch with String values
        String role = "ADMIN";
        switch (role) {
            case "ADMIN":
                System.out.println("Full system access granted.");
                break;
            case "USER":
                System.out.println("Limited user access granted.");
                break;
            default:
                System.out.println("Guest access only.");
        }
    }
}
