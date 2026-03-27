/**
 * HelloApp.java A simple Java application that accepts a user's name as
 * a command-line argument and displays a personalized greeting.
 *
 * UC 1: Display "Hello World" The application should display the message
 * "Hello World" to the console when executed.
 * UC 2: Display User Name The application should accept a user's name as
 * a command-line argument and display a personalized greeting.
 * UC 3: Provide Default Value The application should display a default greeting
 * if no name is provided as a command-line argument.
 *
 * Usage: java HelloApp [name]
 * If a name is provided, it will display "Hello, [Name]!"
 * If no name is provided, it will display "Hello, World!"
 *
 * @author Developer Name
 * @version 3.0
 * @since UC1
 */
public class UC3 {
    public static void main(String[] args) {
        // Default name
        String name = "World";

        // Check if a name is provided as a command-line argument
        if (args.length > 0) {
            name = args[0]; // Use the provided name
        }

        System.out.println("Hello, " + name + "!");
    }
}