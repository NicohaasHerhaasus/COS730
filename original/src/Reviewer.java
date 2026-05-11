public class Reviewer {
    boolean isAvailable;
    String name;
    float workload;


    public Reviewer(String name, float workload, boolean isAvailable) {
        this.name = name;
        this.workload = workload;
        this.isAvailable = isAvailable;
    }

    public void assignReview() {
        IO.println("DEBUG: ASSIGNING REVIEW");
        EvaluationManager evaluationManager = new EvaluationManager();
        evaluationManager.submitScore((int) ((Math.random() * 3)+1));
    }

}
