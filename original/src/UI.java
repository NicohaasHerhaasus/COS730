public class UI {
    public void submitResearchOutput(data UserInput){
        //calls submissioncontroller
        submissionController sc = new submissionController();
        IO.println(sc.submit(UserInput));
        IO.println("DEBUG: SENT TO SUBMISSION CONTROLLER");
    }
}
