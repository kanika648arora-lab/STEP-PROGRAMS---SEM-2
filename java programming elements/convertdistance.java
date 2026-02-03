class DistanceConversionFixed {
    public static void main(String[] args) {
        double distanceKm = 10.8;
        double kmToMilesRatio = 1.6;
        double distanceMiles = distanceKm * kmToMilesRatio;

        System.out.println("The distance " + distanceKm + " km in miles is " + distanceMiles);
    }
}