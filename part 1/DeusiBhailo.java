import java.util.Arrays;
import java.util.List;

// Concrete class for planning the Deusi Bhailo singing event
public class DeusiBhailo extends FestivalActivity {

    List<String> plannedRoutes;
    int numberOfPerformers;

    // Constructor — activity name is always "Deusi Bhailo Program"
    public DeusiBhailo(double estimatedCost, List<String> plannedRoutes, int numberOfPerformers) {
        super("Deusi Bhailo Program", estimatedCost);
        this.plannedRoutes = plannedRoutes;
        this.numberOfPerformers = numberOfPerformers;
    }

    @Override
    public void planActivity() throws FestivalPlanningException {
        // Check 1: Must have at least one route to walk
        if (plannedRoutes.isEmpty()) {
            throw new NoRouteException(
                "No routes planned for Deusi Bhailo! Are we just singing in the living room?"
            );
        }

        // Check 2: Need enough performers for the fun
        if (numberOfPerformers < 3) {
            throw new FestivalPlanningException(
                "Need at least 3 performers for a proper Deusi Bhailo!"
            );
        }

        // All good — plan confirmed
        System.out.println("Deusi Bhailo program with " + numberOfPerformers
            + " performers planned for " + plannedRoutes.size() + " routes!");
    }

    public static void main(String[] args) {
        System.out.println("=== DeusiBhailo Test ===\n");

        // Test 1: Valid program
        DeusiBhailo valid = new DeusiBhailo(
            8000,
            Arrays.asList("Baneshwor", "Koteshwor", "Tinkune"),
            10
        );
        valid.displayOverview();
        try {
            valid.planActivity();
        } catch (NoRouteException e) {
            System.out.println("Route Error: " + e.getMessage());
        } catch (FestivalPlanningException e) {
            System.out.println("Planning Error: " + e.getMessage());
        }

        System.out.println();

        // Test 2: No routes planned
        DeusiBhailo noRoutes = new DeusiBhailo(5000, Arrays.asList(), 8);
        noRoutes.displayOverview();
        try {
            noRoutes.planActivity();
        } catch (NoRouteException e) {
            System.out.println("Route Error: " + e.getMessage());
        } catch (FestivalPlanningException e) {
            System.out.println("Planning Error: " + e.getMessage());
        }

        System.out.println();

        // Test 3: Too few performers
        DeusiBhailo fewPerformers = new DeusiBhailo(
            6000,
            Arrays.asList("Lalitpur", "Bhaktapur"),
            2
        );
        fewPerformers.displayOverview();
        try {
            fewPerformers.planActivity();
        } catch (NoRouteException e) {
            System.out.println("Route Error: " + e.getMessage());
        } catch (FestivalPlanningException e) {
            System.out.println("Planning Error: " + e.getMessage());
        }
    }
}
