public class Math {
    private static double PI = 3.1415926535793;
    public double a;
    public double b;
    public double num;
    public double radius;
    //PI is made into a static value so I can reference it later

    public Math(double a, double b, double num, double radius) {
        this.a = a;
        this.b = b;
        this.num = num;
        this.radius = radius;
        /*Every value from 'a' to 'radius' is initialized, so the user will be able to
        edit in the main.java file and put whatever value they want
         */

    }
    //I included this, so I could initialize it and use it on the other functions
    //static is associated with the class, not with the object
    public static double pow(double a, double b) {
        double num = 1; // <-- this initializes to 1
        for(double i = 0; i < b; i++) {
            /*The way I wrote this, whatever amount 'b' is, it will repeat that amount 'b' is that many times
            so b is raised to the power of 3, then it will repeat that up to 3 times
            i++ increment the number, so like for example
            */
            num = num * a;
        }
        return num;
    }

    public static double abs(double num) {
        if (num < 0) {
            num *= -1;
        }
        return num;
    }
    /* An if statement to convert a negative value into a positive integer, so if for example
    if num was -3, then multiply by a negative value to convert it to a positive value*/

    public static double area(double radius) {
        return Math.pow(radius, 2) * PI;
    }
    /*Now with my area method, I can call my earlier Math.pow method. Instead of setting up by hand here,
    similar to importing Math.pow, I can reference my own pow, set to the squared to 2 and in the main file
    I can put whatever base value I want
     */







    //Anytime it's underline, it means we're going to be using a static method.
    //For the sake of this assignment. Do not use methods from the JAVA API, like the Math.abs.
    //Imagine you're doing this stuff manually, that is the point.
}
