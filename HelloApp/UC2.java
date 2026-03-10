/**
 * HelloApp.java A simple Java application that extends the functionality of
 * HelloApp UC1 by accepting a user's name as a command-line argument and displaying
 * a personalized greeting.
 *
 * UC 1: Display "Hello World" The application should display the message
 * "Hello World" to the console when executed.
 * UC 2: Display User Name The application should accept a user's name as
 * a command-line argument and display a personalized greeting.
 *
 * @author Developer Name
 * @version 1.0
 * @since UC1
 */
public class UC2 {
    public static void main(String[] args) {
        // Get the name from command-line argument
        String name = args[0];
        System.out.println("Hello, " + name + "!");
    }
}