public class Professor {
    private static String chair = "Dr. Visualization";  //<-- The static makes into a global parameter that can be
    //accessed anywhere.
    private String name;

    public Professor(String newName) {
        name = newName; //<-- this initializes the name
    }

    public static String getChair(){
        return chair;
    }

    public String getName() {
        return name;
    }

    public static void setChair(String newChair) {
        chair = newChair;
    }

    public void setName(String newName) {
        name = newName;
    }
}

