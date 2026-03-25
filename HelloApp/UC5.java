/**
 * HelloApp.java The application should accept multiple names as command-line
 * arguments and display a personalized greeting for each user using an enhanced for loop.
 * If no names are provided, it should display "Hello, World!".
 *
 * Usage: java HelloApp [name1] [name2] ... [nameN]
 * If names are provided, it will display "Hello, [Name1], [Name2], ...!" to the console.
 * If no names are provided, it will display "Hello, World!"
 *
 * @author Developer Name
 * @version 5.0
 * @since UC1
 */
public class UC5 {
    public static void main(String[] args) {
        String name = "World";

        if (args.length > 0) {
            StringBuilder nameBuilder = new StringBuilder();
            boolean first = true;
            for (String arg : args) {
                if (!first) {
                    nameBuilder.append(", ");
                }
                nameBuilder.append(arg);
                first = false;
            }
            name = nameBuilder.toString();
        }

        System.out.println("Hello, " + name + "!");
    }
}