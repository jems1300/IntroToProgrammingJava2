package shape;

public abstract class Shape implements Printable {
    protected String color;
    protected boolean filled;
    //Instead of private, they are protected which lets me access it

    public Shape() {
        super();
        color = "red";
        filled = true; //<-- Initial state for boolean
    }

    public Shape(String color, boolean filled) {
        this.color = color; //<-- To set up our parameters
        this.filled = filled;
    }

    public String getColor() {
        return color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    //We need to ask someone's else class notes
    @Override
    public String printState() {
        String state = "The color is "+color+".\n";

        if (filled) {
            state += "The shape is filled.";
        }
        else {
            state += "The shape is not filled";
        }

        return  state;
    }
}
