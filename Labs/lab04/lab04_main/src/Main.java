public class Main {
    public static void main(String[] args) {
        Point startPoint = new Point(0, 0);
        Point endPoint = new Point(3, 4);
        Line line = new Line(startPoint, endPoint);
        //This constructs the line I assume

        endPoint.setXCoordinate(10);

        //Length of the line should be 5
        System.out.println("The length of the line is " + line.getLength());

        Point endPoint2 = line.getEndPoint();
        endPoint2.setXCoordinate(10);
        //This will attempt to change the x coordinate to 10, but because of the deep copy this will not
        //happen as intended

        //Length of the line should be 5
        System.out.println("The length of the line is " + line.getLength());
    }
}