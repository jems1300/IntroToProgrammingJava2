import java.lang.Math;
public class Line {
    private Point startPoint;
    private Point endPoint;

    //Another constructor here
    public Line(Point startPoint, Point endPoint) {
        this.startPoint = new Point(startPoint.getXCoordinate(), startPoint.getYCoordinate());
        this.endPoint = new Point(endPoint.getXCoordinate(), endPoint.getYCoordinate());
    }
    /*As the lessons demonstrated us, this will create a deep copy, an identical copy of the original object that I can
    call upon, so when all is said and done, even if I tried to edit the values on Main.java it should still be 5
    no matter what
     */

    //Two setters here, but calling the deep copy object
    public void setStartPoint(Point startPoint) {
        this.startPoint = new Point(startPoint.getXCoordinate(), startPoint.getYCoordinate());}
    public void setEndPoint(Point endPoint) {
        this.endPoint = new Point(endPoint.getXCoordinate(), endPoint.getYCoordinate());}

    //Two getters, with the same method as above
    public Point getStartPoint() {
        return new Point(startPoint.getXCoordinate(), startPoint.getYCoordinate());}
    public Point getEndPoint() {
        return new Point(endPoint.getXCoordinate(), endPoint.getYCoordinate());}

    //√(𝑥2 − 𝑥1)^2 + (𝑦2 − 𝑦1)^2
    /*We'll put our equation here, and to make it more readable I separated the
    formula into 3 parts, which will get added together and then squared. I ran into
    formatting issues when trying to cram all into line*/
    public double getLength() {
        double result1 = Math.pow(endPoint.getXCoordinate()-startPoint.getXCoordinate(), 2);
        double result2 = Math.pow(endPoint.getYCoordinate()-startPoint.getYCoordinate(), 2);
        return Math.sqrt(result1+result2);
        //Imported lang.Math so I could use the pow and sqrt functions
    }
}
