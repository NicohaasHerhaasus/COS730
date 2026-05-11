import java.util.ArrayList;

public class ReviewerManager {
    ArrayList<Reviewer> availableReviewers = new ArrayList<>();

    public ReviewerManager(){
    }

    public ArrayList<Reviewer> getAvailableReviewers(){
        availableReviewers = database.getInstance().fetchReviewers();
        ArrayList<Reviewer> filterConflicts = filterConflicts(availableReviewers);
        return checkWorkload(filterConflicts);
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
