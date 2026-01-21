import java.util.Date;

public class Loan {
    private double annualInterestRate;
    private int numberOfYears;
    private double loanAmount;
    private Date loanDate; //<-- Import date

    public Loan() { //<-- I typed public double Loan, which doesn't work since there's no return type
        annualInterestRate = 0.07;
        numberOfYears = 15;
        loanAmount = 100000;
        loanDate = new Date(); //<-- as it is, it set it to the current date of time
    }

    public Loan (double annualInterestRate,
                 int numberOfYears, double loanAmount) {
        this.annualInterestRate = annualInterestRate; //<-- They share the same name so you'll want to differentiate
        // with the 'this' keyword
        this.numberOfYears = numberOfYears;
        this.loanAmount = loanAmount;
        loanDate = new Date(); //<-- No loanDate parameter, so no need for 'this'
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public int getNumberOfYears () {
        return numberOfYears;
    }

    public double getLoanAmount () {
        return loanAmount;
    }

    public Date getLoanDate() {
        return loanDate;
    }

    //Above, all the getters will allow us to access information about our loan

    //Setters allows us to update the parameters
    public void setAnnualInterestRate(double annualInterestRate) { //<-- void is going to be return type, not double
        this.annualInterestRate = annualInterestRate; //<-- repeating from earlier, we are dealing with similar names
        // and field, so 'this' keyword will be necessary
    }

    public void setNumberOfYears(int numberOfYears) {
        this.numberOfYears = numberOfYears;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }


    //Similar to our getter methods from above
    public double getMonthlyPayment() {
        double monthlyRate = annualInterestRate / 12;
        return loanAmount * monthlyRate *
                Math.pow(1 + monthlyRate, numberOfYears * 12) /
                Math.pow(1 + monthlyRate, numberOfYears * 12 -1);
    }
    //I'll provide the screenshot of the equation

    public double getTotalPayment() {
        return getMonthlyPayment() * numberOfYears * 12; //12 is the total amount of months
    }
}
