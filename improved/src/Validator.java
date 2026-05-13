public class Validator {
    
    /**
     * Validates the format of input data
     * @param userInput the data to validate
     * @return true if valid, false otherwise
     */
    public boolean validateFormat(data userInput) {
        IO.println("DEBUG: VALIDATING FORMAT");
        return userInput.is_valid();
    }
}
