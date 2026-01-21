public class Main {
    public static void main(String[] args) {
        final double gravity = 1.62;
        //This is a constant that I can call on my print statement, which also affect
        //the main shuttle file and then can kind of insert itself into the gravity variable there

        Shuttle shuttle = new Shuttle(3075, -100, 3.245);
        //And this is where I construct my shuttle

        System.out.println("The shuttle's velocity after 60 seconds is "
                +shuttle.getActualVelocity(60, gravity)+" m/s.");
        System.out.println("The shuttle's position after 60 seconds is "
                +shuttle.getActualPosition(60, gravity)+"E-13m.");
    }
}

//position 3075
//velocity -100
//acceleration 3.245