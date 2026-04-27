package lecture4;
import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // store data in array (0 = name, 1 = age)
        String[] userData = new String[2];
        userData[0] = "";
        userData[1] = "0";

        while (true) {

            int menuSel = displayMenu(in); // menu method

            if (menuSel == 3) {
                processSelection(menuSel, in, userData);
                break;
            }

            processSelection(menuSel, in, userData);
        }

        in.close();
    }

    // Method 1: Display menu
    public static int displayMenu(Scanner in) {
        System.out.println("\nMenu");
        System.out.println("1. Enter data");
        System.out.println("2. Display data");
        System.out.println("3. Exit");
        System.out.print("Enter selection: ");
        return in.nextInt();
    }

    // Method 2: Process switch cases
    public static void processSelection(int menuSel, Scanner in, String[] userData) {

        switch (menuSel) {

            case 1:
                System.out.print("Enter your name: ");
                userData[0] = in.next();

                System.out.print("Enter your age: ");
                userData[1] = in.next();
                break;

            case 2:
                System.out.println("Name: " + userData[0]);
                System.out.println("Age: " + userData[1]);
                break;

            case 3:
                System.out.println("Exiting program...");
                break;

            default:
                System.out.println("Invalid selection!");
        }
    }
}