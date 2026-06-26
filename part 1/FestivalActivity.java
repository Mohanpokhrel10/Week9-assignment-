public abstract class FestivalActivity {

    String activityName;
    double estimatedCost;

    // Constructor sets the activity name and cost
    public FestivalActivity(String activityName, double estimatedCost) {
        this.activityName = activityName;
        this.estimatedCost = estimatedCost;
    }

    public abstract void planActivity() throws FestivalPlanningException;

    public void displayOverview() {
    
        System.out.println("Activity  : " + activityName);
        System.out.println("Est. Cost : Rs. " + estimatedCost);
    
    }
}
