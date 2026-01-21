public class Point {
    private double xCoordinate;
    private double yCoordinate;

    public Point(double xCoordinate, double yCoordinate) {
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }
    //This is my constructor, and will let me initialize it to whatever values I need in Main.java

    //The two setters
    public void setXCoordinate(double xCoordinate) {this.xCoordinate = xCoordinate;}
    public void setYCoordinate(double yCoordinate) {this.yCoordinate = yCoordinate;}

    //The two getters, this will be handy when making my formula in Line.java
    public double getXCoordinate() {return xCoordinate;}
    public double getYCoordinate() {return yCoordinate;}
}
