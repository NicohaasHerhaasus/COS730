import java.util.ArrayList;

public class database {
    private static volatile database instance;
    ArrayList<data> submissions = new ArrayList<>();
    ArrayList<Reviewer> reviewerList = new ArrayList<>();
    ArrayList<Integer> score = new ArrayList<>();

    private database(){
        // Initialize with available reviewers
        reviewerList.add(new Reviewer("reviewer1", 1.5f, true));
        reviewerList.add(new Reviewer("reviewer2", 1.2f, false));
        reviewerList.add(new Reviewer("reviewer3", 1.0f, true));
        reviewerList.add(new Reviewer("reviewer4", 0.8f, false));
        reviewerList.add(new Reviewer("reviewer5", 0.5f, true));
    }

    public static database getInstance(){
        if(instance == null){
            synchronized(database.class){
                if(instance == null){
                    instance = new database();
                }
            }
        }
        return instance;
    }

    /**
     * Saves a submission to the database
     * @param userInput the data to save
     * @return true if successful
     */
    public boolean saveSubmission(data userInput){
        IO.println("DEBUG: SAVING SUBMISSION");
        submissions.add(userInput);
        return true;
    }

    /**
     * Retrieves all available reviewers from the database
     * @return list of reviewers
     */
    public ArrayList<Reviewer> fetchReviewers(){
        IO.println("DEBUG: FETCHING REVIEWERS");
        return reviewerList;
    }

    /**
     * Saves a reviewer's score for the current submission
     * @param score the score to save
     */
    public void saveScore(int score){
        this.score.add(score);
    }

    /**
     * Clears all scores for a new submission
     */
    public void clearScores(){
        this.score.clear();
    }

    /**
     * Gets all scores for the current submission
     * @return list of scores
     */
    public ArrayList<Integer> getScores(){
        return this.score;
    }
}
