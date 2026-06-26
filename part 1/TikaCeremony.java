public class TikaCeremony extends FestivalActivity {

    int expectedGuests;
    String mainFamilyElder;

    // Constructor — activity name is always "Tika Ceremony"
    public TikaCeremony(double estimatedCost, int expectedGuests, String mainFamilyElder) {
        super("Tika Ceremony", estimatedCost);
        this.expectedGuests = expectedGuests;
        this.mainFamilyElder = mainFamilyElder;
    }

    @Override
    public void planActivity() throws FestivalPlanningException {
        if (expectedGuests < 5) {
            throw new InvalidGuestCountException(
                "Not enough guests for a lively Tika! Is everyone on vacation?"
            );
        }

    
        if (estimatedCost > 50000) {
            throw new BudgetExceededException(
                "Tika budget too high! Is this for the whole village?"
            );
        }

        System.out.println("Tika ceremony with " + mainFamilyElder
            + " planned successfully for " + expectedGuests + " guests!");
    }


    public static void main(String[] args) {
        System.out.println("=== TikaCeremony Test ===\n");


        TikaCeremony valid = new TikaCeremony(30000, 20, "Baa (Father)");
        valid.displayOverview();
        try {
            valid.planActivity();
        } catch (InvalidGuestCountException e) {
            System.out.println("Guest Error: " + e.getMessage());
        } catch (BudgetExceededException e) {
            System.out.println("Budget Error: " + e.getMessage());
        } catch (FestivalPlanningException e) {
            System.out.println("General Error: " + e.getMessage());
        }

        System.out.println();


        TikaCeremony fewGuests = new TikaCeremony(15000, 2, "Hajurba (Grandfather)");
        fewGuests.displayOverview();
        try {
            fewGuests.planActivity();
        } catch (InvalidGuestCountException e) {
            System.out.println("Guest Error: " + e.getMessage());
        } catch (BudgetExceededException e) {
            System.out.println("Budget Error: " + e.getMessage());
        } catch (FestivalPlanningException e) {
            System.out.println("General Error: " + e.getMessage());
        }

        System.out.println();

      
        TikaCeremony bigBudget = new TikaCeremony(75000, 20, "Aama (Mother)");
        bigBudget.displayOverview();
        try {
            bigBudget.planActivity();
        } catch (InvalidGuestCountException e) {
            System.out.println("Guest Error: " + e.getMessage());
        } catch (BudgetExceededException e) {
            System.out.println("Budget Error: " + e.getMessage());
        } catch (FestivalPlanningException e) {
            System.out.println("General Error: " + e.getMessage());
        }
    }
}
