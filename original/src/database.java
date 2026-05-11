import java.util.ArrayList;
public class database {
    private static volatile database instance;
    ArrayList<data> submissions = new ArrayList<>();
    ArrayList<Reviewer> reviewerList = new ArrayList<>();
    ArrayList<Integer>  score = new ArrayList<>();

    private database(){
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

    public boolean saveSubmission(data UserInput){
        IO.println("DEBUG: SAVING SUBMISSION");
        submissions.add(UserInput);
        return true;
    }

    public ArrayList<Reviewer> fetchReviewers(){
        IO.println("DEBUG: FETCHING REVIEWERS");
        return reviewerList;
    }

    public void saveScore(int score){
        this.score.add(score);
    }

    public void clearScores(){
        this.score.clear();
    }
}
