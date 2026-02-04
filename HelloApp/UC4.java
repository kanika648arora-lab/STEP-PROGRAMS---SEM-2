/**
 * UC4.java The application should accept multiple names as command-line
 * arguments and display a personalized greeting for each user.
 *
 * Usage: java UC4 [name1] [name2] ... [nameN]
 * If names are provided, it will display "Hello, [Name1], [Name2], ...!" to the console.
 * If no names are provided, it will display "Hello, World!"
 *
 * @author Developer Name
 * @version 4.0
 * @since UC1
 */
public class UC4 {
    public static void main(String[] args) {
        String name = "World";

        if (args.length > 0) {
            StringBuilder nameBuilder = new StringBuilder();
            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);
                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }
            name = nameBuilder.toString(); // Use the provided names
        }

        System.out.println("Hello, " + name + "!");
    }
}