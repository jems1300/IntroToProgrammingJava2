public class CalculatorException extends Exception {
    public CalculatorException() {
        super("Something went wrong during calculations! YOU DINGUS");
    }

    public CalculatorException(String message) {
        super(message);
    }
}
