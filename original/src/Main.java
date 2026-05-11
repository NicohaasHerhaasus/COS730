public class Main {
    public static void main(String[] args) {
        IO.println("Hello and welcome researcher!");

        data dataset1 = new data(true, 2);
        data dataset2 = new data(true, 5);
        data dataset3 = new data(false, 3000);

        UI ui = new UI();
        IO.println("DEBUG: SUBMITTING DATASET 1");
        ui.submitResearchOutput(dataset1);
        IO.println("DEBUG: SUBMITTING DATASET 2");
        ui.submitResearchOutput(dataset2);
        IO.println("DEBUG: SUBMITTING DATASET 3");
        ui.submitResearchOutput(dataset3);
    }
}
