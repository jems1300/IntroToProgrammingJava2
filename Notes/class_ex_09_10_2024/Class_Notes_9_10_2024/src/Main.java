public class Main {
    public static void main(String[] args) {
        Loan loan = new Loan(); //<-- To create out object, lowercase loan to tell apart from our class

        //Testing our getters in action
        //You can use the printf method alongside %.2f%n to reduce the decimal points
        //however there might be some caveats doing that. What caveats? I don't know tbh
        System.out.printf("Your monthly payment is $"+"%.2f%n", loan.getMonthlyPayment());
        System.out.printf("Your total payment is $"+"%.2f%n", loan.getTotalPayment());
    }
}

