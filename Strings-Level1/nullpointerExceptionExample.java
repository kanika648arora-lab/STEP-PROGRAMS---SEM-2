public class nullpointerExceptionExample {

    static void generateException() {
        String text = null;
        if (text == null) {
            throw new NullPointerException("text is null");
        }
        System.out.println(text.length());
    }

    static void handleException() {
        String text = null;

        try {
            if (text == null) {
                throw new NullPointerException("text is null");
            }
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled");
        }
    }

    public static void main(String[] args) {

        try {
            generateException();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException generated");
        }

        handleException();
    }
}