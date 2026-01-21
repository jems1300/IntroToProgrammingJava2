
public class Shuttle {
    private double position;
    private double velocity;
    private double acceleration;

    public Shuttle (double position, double velocity, double acceleration) {
        this.position = position;
        this.velocity = velocity;
        this.acceleration = acceleration;
    }
    /*
    The constructor initializes the three fields, so in the main file I can go ahead and build the shuttle
     */

    //The three getters below will each return their own field
    public double getPosition() {return position;}
    public double getVelocity() {return velocity;}
    public double getAcceleration() {return acceleration;}

    //The three setters below will update the respective field in the main
    public void setPosition(double position) {this.position = position;}
    public void setVelocity(double velocity) {this.velocity = velocity;}
    public void setAcceleration(double acceleration) {this.acceleration = acceleration;}

    //the return below represents the velocity formula, likewise for the position
    public double getActualVelocity(double time, double gravity) {
        return velocity + acceleration * time + gravity * time;
    }
    /*Now with all my setters and getters set up, I can call on velocity and acceleration,
    which have their values assigned on the main.java file when constructed through the shuttle object.
    */
    public double getActualPosition(double time, double gravity) {
        return position + velocity * time + (acceleration/2) * Math.pow(time, 2) - (gravity/2) * Math.pow(time, 2);
    }
    //I'll admit, I'm not sure why it's returning 0.0, I'm hoping the math checks out
}
