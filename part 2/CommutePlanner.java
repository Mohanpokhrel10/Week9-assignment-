public class CommutePlanner {

    public static void planMyCommute(String origin, String destination,
                                     RouteValidator validator, NavigationService navigator) {

        System.out.println("Planning your commute from " + origin + " to " + destination + "...");

        try {
            navigator.navigate(origin, destination, validator);

        } catch (NavigationFailedException e) {
            // Check if there's a chained cause to give a more specific message
            Throwable cause = e.getCause();

            if (cause instanceof SameLocationException) {
                System.out.println("Cannot plan: You're already there! (" + cause.getMessage() + ")");

            } else if (cause instanceof InvalidRouteException) {
                System.out.println("Cannot plan: Invalid route details. (" + cause.getMessage() + ")");

            } else {
                // No chained cause — direct GPS or system issue
                System.out.println("Cannot plan: GPS issue. (" + e.getMessage() + ")");
            }

        } finally {
            // This ALWAYS runs whether success or failure
            System.out.println("Commute planning for " + origin + " to " + destination + " completed.\n");
        }
    }

    public static void main(String[] args) {

            System.out.println(" KATHMANDU COMMUTE GPS APP ");


        KathmanduTrafficValidator validator = new KathmanduTrafficValidator();
        GPSNavigationModule gps = new GPSNavigationModule();

    
        System.out.println("--- Scenario 1: Same Location ---");
        planMyCommute("Baneshwor", "Baneshwor", validator, gps);

        
        System.out.println("--- Scenario 2: Valid Route ---");
        planMyCommute("Thamel", "Patan", validator, gps);


        System.out.println("--- Scenario 3: Kalanki GPS Disaster ---");
        planMyCommute("Kalanki", "Balaju", validator, gps);

  
        System.out.println("--- Scenario 4: Another Valid Route ---");
        planMyCommute("Ratnapark", "Koteshwor", validator, gps);

         System.out.println("║  App done! Traffic still your problem though.");
    
    }
}
