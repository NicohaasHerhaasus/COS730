import java.util.ArrayList;

public class ReviewerManager {
    
    public void conductReview(){
        ArrayList<Reviewer> eligibleReviewers = getAvailableReviewers();
        
        for(Reviewer reviewer : eligibleReviewers){
            reviewer.submitScore();
        }
        
        EvaluationManager evaluationManager = new EvaluationManager();
        evaluationManager.startEvaluation();
    }
    

    public ArrayList<Reviewer> getAvailableReviewers(){
        ArrayList<Reviewer> allReviewers = database.getInstance().fetchReviewers();
        ArrayList<Reviewer> filtered = filterConflicts(allReviewers);
        return checkWorkload(filtered);
    }

    public ArrayList<Reviewer> filterConflicts(ArrayList<Reviewer> reviewers){
        ArrayList<Reviewer> resultList = new ArrayList<>();
        for(Reviewer reviewer : reviewers){
            if(reviewer.isAvailable){
                resultList.add(reviewer);
            }
        }
        return resultList;
    }

    public ArrayList<Reviewer> checkWorkload(ArrayList<Reviewer> reviewers){
        ArrayList<Reviewer> resultList = new ArrayList<>();
        for(Reviewer reviewer : reviewers){
            if(reviewer.workload <= 1){
                resultList.add(reviewer);
            }
        }
        return resultList;
    }
}
