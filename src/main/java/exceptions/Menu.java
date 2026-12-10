
package exceptions;

public class Menu {

    // Validate and display menu option
    public void displayMenuOption(int opt) throws InvalidOptionException {

        if (opt < 1 || opt > 3) {
            throw new InvalidOptionException(
                    "The option must be between 1 and 3"
            );
        }

        System.out.println("Menu option " + opt + " selected");
    }

    // Convert String to Integer and handle invalid input
    public void selectOption(String optStr) throws InvalidOptionException {

        try {
            int opt = Integer.parseInt(optStr);

            displayMenuOption(opt);

        } catch (NumberFormatException e) {

            throw new InvalidOptionException(
                    "Invalid menu option: " + optStr, e
            );
        }
    }
}
