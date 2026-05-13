import java.util.ArrayList;

public class EvaluationManager {
    private NotificationService notificationService;

    public EvaluationManager(){
        this.notificationService = new NotificationService();
    }

    /**
     * Starts the evaluation process for all collected review scores
     * This is called after all reviewers have submitted their scores
     */
    public void startEvaluation(){
        ArrayList<Integer> scores = database.getInstance().getScores();
        
        if(scores.isEmpty()){
            IO.println("DEBUG: NO SCORES TO EVALUATE");
            return;
        }
        
        float average = calculateAverage(scores);
        IO.println("DEBUG: AVERAGE: " + average);
        
        boolean consensus = checkConsensus(scores);
        IO.println("DEBUG: CONSENSUS: " + consensus);
        
        applyRules(average, consensus);
    }

    /**
     * Calculates the average of all review scores
     * @param scores list of scores to average
     * @return average score
     */
    public float calculateAverage(ArrayList<Integer> scores){
        float sum = 0;
        for(int i : scores){
            sum = sum + i;
        }
        return sum / scores.size();
    }

    /**
     * Checks if all reviewers reached consensus (all scores are the same)
     * @param scores list of scores to check
     * @return true if consensus reached, false otherwise
     */
    public boolean checkConsensus(ArrayList<Integer> scores){
        int initial = scores.get(0);
        for (int i = 1; i < scores.size(); i++) {
            if(scores.get(i) != initial){
                return false;
            }
        }
        return true;
    }

    /**
     * Applies decision rules based on average score and consensus
     * @param average the average score
     * @param consensus whether consensus was reached
     */
    public void applyRules(float average, boolean consensus){
        if (consensus && average >= 2.0f){
            // Consensus with high score: Accept
            this.notificationService.notifyAcceptance();
        }
        else if(!consensus && average >= 2.0f){
            // No consensus but high average: Reject
            this.notificationService.notifyRejection();
        }
        else {
            // Low average or undefined: Request revision
            this.notificationService.notifyRevision();
        }
    }
}
