public class Reviewer {
    boolean isAvailable;
    String name;
    float workload;

    public Reviewer(String name, float workload, boolean isAvailable) {
        this.name = name;
        this.workload = workload;
        this.isAvailable = isAvailable;
    }

    /**
     * Submits a review score for the current submission
     * This reviewer generates a random score and submits it to the database
     */
    public void submitScore() {
        IO.println("DEBUG: ASSIGNING REVIEW");
        int reviewScore = (int) ((Math.random() * 3) + 1);
        database.getInstance().saveScore(reviewScore);
    }
}
