import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class Main {
    public static void main(String[] args) {
        BigInteger firstNumber = new BigInteger("1234321232515123542156");
        BigInteger secondNumber = BigInteger.valueOf(2);

        BigInteger product = firstNumber.multiply(secondNumber);

        System.out.println(product);

        BigDecimal thirdNumber = new BigDecimal("2.0");
        BigDecimal fourthNumber = new BigDecimal("3");

        BigDecimal quotient = thirdNumber.divide(fourthNumber, 20,
                RoundingMode.HALF_UP); //The order that I put them matter, for division.
        //HALF_UP rounds to the closest number up

        System.out.println(quotient);

        System.out.println(fourthNumber.compareTo(thirdNumber));
    }
}