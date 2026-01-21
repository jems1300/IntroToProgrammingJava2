public class Rational extends Number implements Comparable<Rational>{
    private long numerator;
    private long denominator; //<-- Long lets the numbers be as long as possible

    public Rational() {
        numerator = 1;
        denominator = 1;
    }

    public Rational(long numerator, long denominator) {
        this.numerator = numerator / gcd(numerator, denominator);
        this.denominator = denominator / gcd(numerator, denominator);
    }

    public long getNumerator() {
        return numerator;
    }

    public long getDenominator() {
        return denominator;
    }

    public Rational add(Rational secondRational) {
        long a = this.numerator;
        long b = this.denominator;
        long c = secondRational.numerator;
        long d = secondRational.denominator;
        return new Rational(a * d + b * c, b * d);
    }

    public Rational subtract(Rational secondRational) {
        long a = this.numerator;
        long b = this.denominator;
        long c = secondRational.numerator;
        long d = secondRational.denominator;
        return new Rational(a * d - b * c, b * d);
    }

    public Rational multiply(Rational secondRational) {
        long a = this.numerator;
        long b = this.denominator;
        long c = secondRational.numerator;
        long d = secondRational.denominator;
        return new Rational(a * c, b * d);

    }

    public Rational divide(Rational secondRational) {
            long a = this.numerator;
            long b = this.denominator;
            long c = secondRational.numerator;
            long d = secondRational.denominator;
            return new Rational(a * d, b * c);
    }


    //Make sure these behave in a consistent matter
    @Override
    public byte byteValue() {
        return (byte) doubleValue();
    }

    @Override
    public short shortValue() {
        return (short) doubleValue();
    }

    @Override
    public int intValue() {
        return(int) doubleValue();
    }

    @Override
    public long longValue() {
        return (long) doubleValue();
    }

    @Override
    public float floatValue() {
        return (float) doubleValue();
    }

    @Override
    public double doubleValue() {
        return(double) numerator/denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Rational) {
            return this.subtract((Rational) obj).numerator == 0;
        }
        return false;
    }

    @Override
    public int compareTo(Rational otherRational) {
        Rational diff = this.subtract(otherRational);
        if (diff.numerator < 0) {
            return -1;
        }
        else if (diff.numerator > 0) {
            return 1;
        }
        else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return numerator + " / " + denominator;
    }

    private long gcd(long n, long d) {
        long gcd = 1; //Test some possible factors in the numerator and denominator
        //gcd = greatest common divisor

        //
        // 15, 6
        for (long factor = 2; factor < Math.min(n, d); factor++) {
            if (n % factor == 0 && d % factor == 0) {
                gcd = factor;
            }
        }
        return gcd;

    }
}

