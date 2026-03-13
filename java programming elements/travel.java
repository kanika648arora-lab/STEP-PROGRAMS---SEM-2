import java.util.Scanner;

class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter traveler name: ");
        String name = input.nextLine();

        System.out.print("Enter departure city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from start to via city: ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from via to final city: ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter time taken from start to via city (minutes): ");
        int timeFromToVia = input.nextInt();

        System.out.print("Enter time taken from via to final city (minutes): ");
        int timeViaToFinalCity = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " + fromCity + 
                           " to " + toCity + " via " + viaCity + " is " + totalDistance + 
                           " km and the Total Time taken is " + totalTime + " minutes");
        input.close();
    }
}