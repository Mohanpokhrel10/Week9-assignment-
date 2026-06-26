public class GPSNavigationModule implements NavigationService {

    @Override
    public void navigate(String startPoint, String endPoint, RouteValidator validator)
            throws NavigationFailedException {

        System.out.println("Attempting to navigate from " + startPoint + " to " + endPoint + "...");

               if (startPoint.equalsIgnoreCase("Kalanki")) {
            throw new NavigationFailedException(
                "GPS signal lost near Kalanki! Welcome to Kathmandu traffic!"
            );
        }

             try {
            validator.isValidCommuteRoute(startPoint, endPoint, simulatedDistance(startPoint, endPoint));
        } catch (InvalidRouteException e) {
      
            throw new NavigationFailedException("Route validation failed!", e);
        }

              System.out.println("Navigation successful! Estimated time: 20 minutes (or 2 hours depending on traffic).");
    }

    
    private double simulatedDistance(String start, String end) {
        return 5.0; 
    }
    public static void main(String[] args) {
        System.out.println("=== GPSNavigationModule Test ===\n");

        GPSNavigationModule gps = new GPSNavigationModule();
        KathmanduTrafficValidator validator = new KathmanduTrafficValidator();

       
        System.out.println("--- Test 1: Valid Route ---");
        runNav(gps, "Thamel", "Patan", validator);

       
        System.out.println("--- Test 2: Same Location ---");
        runNav(gps, "Baneshwor", "Baneshwor", validator);


        System.out.println("--- Test 3: Kalanki GPS Loss ---");
        runNav(gps, "Kalanki", "Balaju", validator);
    }

    private static void runNav(GPSNavigationModule gps, String from, String to, RouteValidator v) {
        try {
            gps.navigate(from, to, v);
        } catch (NavigationFailedException e) {
            System.out.println("Navigation Failed: " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("  Caused by: " + e.getCause().getMessage());
            }
        }
        System.out.println();
    }
}
