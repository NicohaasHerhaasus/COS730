import java.util.ArrayList;

public class EvaluationManager {
    NotificationService notificationService = new NotificationService();
    public EvaluationManager(){}

    public void startEvaluation(){
        float average = calculateAverage(database.getInstance().score);
        IO.println("DEBUG: AVERAGE: "+average);
        boolean consensus = checkConsensus(database.getInstance().score);
        IO.println("DEBUG: CONSENSUS: "+consensus);
        applyRules(average,consensus);
    }

    public void submitScore(int score){
        IO.println("DEBUG: SAVING SCORE");
        database.getInstance().saveScore(score);
    }

    public float calculateAverage(ArrayList<Integer> score){
        float sum = 0;
        for(int i : score){
            sum = sum + i;
        }
        return sum/score.size();
    }

    public boolean checkConsensus(ArrayList<Integer> score){
        int initial = score.get(0);
        for (int i = 1; i < score.size(); i++) {
            if(score.get(i) != initial){
                return false;
            }
        }
        return true;
    }

    public void applyRules(float average,boolean consensus){
        if (consensus && average >= 2.0f){
            //notify accepted
            this.notificationService.notifyAcceptance();
        }
        else if(!consensus && average >= 2.0f){
            //notify rejected
            this.notificationService.notifyRejection();
        }
        else {
            //notify revision
            this.notificationService.notifyRevision();
        }
    }

}
