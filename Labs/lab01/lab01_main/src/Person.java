import java.util.Random;
//This is my main constructor, and they're initially set as private as ideally it won't be accessible anywhere else
//other than by getter and setter methods
public class Person {
    private String name;
    private int ssn; // <-- "Private field is assigned but never accessed" I couldn't figure out how to fix this, please
    //if isn't too much trouble, leave a note

    public Person(String newName, int newSSN) {
        name = newName;
        ssn = newSSN();
    }

    /* This is a simple getter method, since the names are listed private, from what I understand this makes it possible
    for it to actually be accessible and called upon if needed */
    public String getName() {
        return name;
    }

    /* I diverged somewhat from Lab instructions and imported the java.util.Random to generate random 9-digit numbers.
    After some googling/youtub-ing I came to a half-solution so the generated number would remain consistent and
    wouldn't generate everytime I called upon it. This time I made a new getter and initialized it in the constructor
    field for ssn so whenever the number would generate, it would store it. It would be retrieved by the getSSN when
    called in the main file subsequently*/
    private int newSSN() {
        Random randomSSN = new Random();
        return 100000000 + Math.abs(randomSSN.nextInt(999999999)); // <-- Made it so it only generates 9 digits
    }// and Math.abs make sures the value *always* returns as a positive integer

    public int getSSN() {
        return ssn; //After the new SSN is generated, this returns it and make it visible in the print output :)
    }
    /* I was unable to use a return statement on public void, so the "this" keyword helps me circumvent that.
    The "this" keyword, if I had to explain it in my terms would be assigning the object to the current
    instance at the very top, and as the setter method let's me modify it in the Main.java to a new name */
    public void setName(String newName){
        //this.name = name;
        name = newName;
    }
}
