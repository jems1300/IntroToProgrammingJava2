public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("Jonathan Medina", 123456789);
        //This is object that I created with a name and provided SSN, they will later be used and called upon.

        System.out.println("The name of this person is "+person1.getName());
        System.out.println("The ssn of this person is "+person1.getSSN());
        //And from getSSN, both print outputs both generate random 9-digit SSN codes

        person1.setName("Genghis Khan");
        //After setting up my setter method in Person.java, now I'm able to update the name to whatever I want

        System.out.println("The name of this person is "+person1.getName());
        System.out.println("The ssn of this person is "+person1.getSSN());

    }
}