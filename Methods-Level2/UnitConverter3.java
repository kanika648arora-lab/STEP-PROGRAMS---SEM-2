import java.util.Scanner;

class UnitConverter3 {

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double convertPoundsToKg(double pounds) {
        return pounds * 0.453592;
    }

    public static double convertKgToPounds(double kg) {
        return kg * 2.20462;
    }

    public static double convertGallonsToLiters(double gallons) {
        return gallons * 3.78541;
    }

    public static double convertLitersToGallons(double liters) {
        return liters * 0.264172;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        System.out.print("Enter Celsius: ");
        double celsius = sc.nextDouble();

        System.out.print("Enter Pounds: ");
        double pounds = sc.nextDouble();

        System.out.print("Enter Kilograms: ");
        double kg = sc.nextDouble();

        System.out.print("Enter Gallons: ");
        double gallons = sc.nextDouble();

        System.out.print("Enter Liters: ");
        double liters = sc.nextDouble();

        System.out.println("Fahrenheit to Celsius: " +
                convertFahrenheitToCelsius(fahrenheit));

        System.out.println("Celsius to Fahrenheit: " +
                convertCelsiusToFahrenheit(celsius));

        System.out.println("Pounds to Kilograms: " +
                convertPoundsToKg(pounds));

        System.out.println("Kilograms to Pounds: " +
                convertKgToPounds(kg));

        System.out.println("Gallons to Liters: " +
                convertGallonsToLiters(gallons));

        System.out.println("Liters to Gallons: " +
                convertLitersToGallons(liters));

        sc.close();
    }
}