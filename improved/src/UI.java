public class UI {
    
    /**
     * Handles submission of research output from a researcher
     * Delegates to the submission controller for processing
     * @param userInput the research data to submit
     */
    public void submitResearchOutput(data userInput){
        submissionController sc = new submissionController();
        IO.println(sc.submit(userInput));
        IO.println("DEBUG: SENT TO SUBMISSION CONTROLLER");
    }
}
