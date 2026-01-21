public abstract class Bird {
    //This is original abstract class, so say if we were to add another animal, we would use Bird as a base template
    protected String name;

    public Bird() {name = "bird";}

    public Bird(String name) {this.name = name;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String fly() {return "this creature is flying. \n you must run";}

    public String toString() {
        return "This is a(n) "+name+"\n.";
    }

    public String swim() {
        return "placeholder";
    }

    //I set the strings as placeholders since Penguin is going to override these prompts
}
