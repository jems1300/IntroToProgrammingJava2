public class Calculator {
    public static double add(double op1, double op2) throws CalculatorException {
        double sum = op1 + op2;
        if (Double.isInfinite(sum)) {
            throw new CalculatorException("Something went wrong while adding. You must run");
        }
        return sum;
    }

    public static double subtract(double op1, double op2) throws CalculatorException {
        double subtract = op1 - op2;
        if (Double.isInfinite(subtract())) {
            throw new CalculatorException("Something went wrong while adding. You must run");
        }
        return subtract;
}

// division
