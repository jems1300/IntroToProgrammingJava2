public class CircleWithException {
    private double radius;

    public CircleWithException() {
        radius = 1;
    }

    public CircleWithException(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative");
        }
        //This is a check to make sure the radius is not negative
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative");
        }
    }

    public double getArea() {
        try {
            double area = Math.PI * radius * radius;
            checkArea(area);
            return area;
        }
        catch ()
    }

    private void checkArea(double area) {
        if (Double.isInfinite(area)) {
            throw new ArithmeticException("Area is too large");
        }
    }
}
