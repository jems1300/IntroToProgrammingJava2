import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BigDecimal firstNum = new BigDecimal("2780500000");
        BigDecimal secondNum = new BigDecimal("1832800000");
        BigDecimal thirdNum = new BigDecimal("9142400");
        //Type it into strings, since int value is too large (i think that's how it works)
        //(2780500000 + 1832800000) * 9142400
        BigDecimal result = thirdNum.multiply(firstNum.add(secondNum));
        System.out.println(result);

        BigDecimal fourthNum = new BigDecimal("79731826");
        BigDecimal fifthNum = new BigDecimal("27919154");
        BigDecimal sixthNum = new BigDecimal("192662214147");
        BigDecimal result2 = fourthNum.multiply(fifthNum).subtract(sixthNum);
        //79731826 * 27919154 - 192662214147
        System.out.println(result2);
    }
}