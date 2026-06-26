import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Master planner that runs all festival activities together
public class DashainFestivalPlanner {

    // Loops through all activities, plans each one, and handles any exceptions
    public static void executeFestivalPlan(List<FestivalActivity> activities) {
        for (FestivalActivity activity : activities) {
            // Show a summary before attempting to plan
            activity.displayOverview();

            try {
                activity.planActivity();

            } catch (InvalidGuestCountException e) {
                System.out.println("Planning Warning (Guests): " + e.getMessage());

            } catch (BudgetExceededException e) {
                System.out.println("Planning Warning (Budget): " + e.getMessage());

            } catch (NoRouteException e) {
                System.out.println("Planning Warning (Routes): " + e.getMessage());

            } catch (FestivalPlanningException e) {
                // Catches any other FestivalPlanningException not caught above
                System.out.println("General Planning Error: " + e.getMessage());

            } finally {

                System.out.println("Activity planning attempt for ["
                    + activity.activityName + "] completed.\n");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(" DASHAIN FESTIVAL MASTER PLANNER ");

        List<FestivalActivity> festivalPlan = new ArrayList<>();

        

    
        festivalPlan.add(new TikaCeremony(  3000, 25, "Baa (Father)"));

        
        festivalPlan.add(new TikaCeremony(505, 3, "Hajurba (Grandfather)"));

     
        festivalPlan.add(new TikaCeremony(1005, 40, "Aama (Mother)"));

        // Valid: routes and performers all set
        festivalPlan.add(new DeusiBhailo(
            10000,
            Arrays.asList("Kathmandu", " alitpur", "Bhaktapur", "Syangja "),
            12
        ));

        festivalPlan.add(new DeusiBhailo(00, new ArrayList<>(), 6));

    
        festivalPlan.add(new DeusiBhailo(
            5000,
            Arrays.asList("Lalitpur", "Bhaktapur"),
            1
        ));

    
        executeFestivalPlan(festivalPlan);

        System.out.println("        Dashain Planning Session Done!       ");
        System.out.println("  May your festival be joyful and on budget! ");
            }
}
