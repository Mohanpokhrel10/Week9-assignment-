public class KathmanduTrafficValidator implements RouteValidator {

    @Override
    public boolean isValidCommuteRoute(String origin, String destination, double distanceKm)
            throws InvalidRouteException {

        
        if (origin.equalsIgnoreCase(destination)) {
            throw new SameLocationException(
                "Origin and destination cannot be the same! Are you just spinning in circles, Damodar?"
            );
        }

        
             if (distanceKm < 0.1 || distanceKm > 30) {
            throw new InvalidRouteException(
                "Distance " + distanceKm + "km is unrealistic for Kathmandu commute!"
            );
        }

        return true; // All good!
    }

    public static void main(String[] args) {
        System.out.println("=== KathmanduTrafficValidator Test ===\n");

        KathmanduTrafficValidator validator = new KathmanduTrafficValidator();

        
        test(validator, "Thamel", "Patan", 5.0);

        
        test(validator, "Baneshwor", "Baneshwor", 5.0);

        test(validator, "Thamel", "NewRoad", 0.05);

        test(validator, "Ratnapark", "Nagarkot", 35.0);
    }

    private static void test(KathmanduTrafficValidator v, String from, String to, double km) {
        System.out.println("Route: " + from + " → " + to + " (" + km + " km)");
        try {
            boolean result = v.isValidCommuteRoute(from, to, km);
            System.out.println("Valid: " + result);
        } catch (SameLocationException e) {
            System.out.println("Same Location Error: " + e.getMessage());
        } catch (InvalidRouteException e) {
            System.out.println("Invalid Route Error: " + e.getMessage());
        }
        System.out.println();
    }
}
