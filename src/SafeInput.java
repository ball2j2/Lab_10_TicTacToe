import java.util.Scanner;

public class SafeInput {


    public static int getRangedInt(Scanner console, String prompt, int low, int high) {
        int ret = low; // default
        boolean done = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (console.hasNextInt()) {
                ret = console.nextInt();
                console.nextLine(); // clear buffer
                if (ret >= low && ret <= high) {
                    done = true;
                } else {
                    System.out.println("Value out of range. Try again.");
                }
            } else {
                // consume invalid token and retry
                String trash = console.nextLine();
                System.out.println("Invalid integer input: \"" + trash + "\". Try again.");
            }
        } while (!done);
        return ret;
    }


    public static boolean getYNConfirm(Scanner console, String prompt) {
        String input = "";
        do {
            System.out.print(prompt + " (Y/N): ");
            input = console.nextLine().trim();
            if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("YES")) {
                return true;
            } else if (input.equalsIgnoreCase("N") || input.equalsIgnoreCase("NO")) {
                return false;
            } else {
                System.out.println("Please respond with Y or N.");
            }
        } while (true);
    }
}

