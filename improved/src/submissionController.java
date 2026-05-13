import java.util.ArrayList;

public class submissionController {
    
    /**
     * 
     * @param userInput the research data to submit
     * @return status message
     */
    public String submit(data userInput){
        // Step 1: Validate the submission format
        Validator validator = new Validator();
        boolean isValid = validator.validateFormat(userInput);
        
        if(!isValid){
            return "\u001B[31mTO UI: ERROR\u001B[0m";
        }
        
        IO.println("DEBUG: DATA IS VALID");
        
        // Step 2: Clear previous scores and save the new submission
        database.getInstance().clearScores();
        boolean saved = database.getInstance().saveSubmission(userInput);
        IO.println("DEBUG SUBMISSION CONFIRMATION: " + saved);
        
        // Step 3: Delegate review process to ReviewerManager
        // ReviewerManager orchestrates: getting reviewers, requesting reviews, and starting evaluation
        ReviewerManager reviewerManager = new ReviewerManager();
        reviewerManager.conductReview();
        
        return "SUBMISSION COMPLETED";
    }
}
