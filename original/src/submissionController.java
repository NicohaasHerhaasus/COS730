import java.util.ArrayList;

public class submissionController {
    public String submit(data UserInput){
        //call validator
        Validator validator = new Validator();
        if(validator.validateFormat(UserInput)){
            IO.println("DEBUG: DATA IS VALID");
            database.getInstance().clearScores();
            IO.println("DEBUG SUBMISSION CONFIRMATION: "+database.getInstance().saveSubmission(UserInput));
            //get available reviewers
            ReviewerManager reviewerManager = new ReviewerManager();
            ArrayList<Reviewer> availableReviewers = reviewerManager.getAvailableReviewers();
            for(Reviewer reviewer : availableReviewers){
                reviewer.assignReview();
            }
            //start evaluation
            EvaluationManager evaluationManager = new EvaluationManager();
            evaluationManager.startEvaluation();
            return "SUBMISSION COMPLETED";
        }
        else{
            return "\u001B[31mTO UI: ERROR\u001B[0m";
        }
    }
}
