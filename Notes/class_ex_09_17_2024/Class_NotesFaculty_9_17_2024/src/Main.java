public class Main {
    public static void main(String[] args) {
        Faculty myFaculty = new Faculty("Fletcher", "Band Instructor");
        Course myCourse = new Course("Band", myFaculty);

    //    myFaculty.setName("David Martinez");
    //    myFaculty.setPosition("Edgerunner Lecturer");
        Faculty newFaculty = myCourse.getFaculty(); //<-- pulling our faculty in our course object

        newFaculty.setName("David Martinez");
        newFaculty.setPosition("Edgerunner Lecturer");

        System.out.println(myCourse.getTitle());
        System.out.println(myCourse.getFaculty().getName()); /*<-- The name is private, so we're
        going have to use a getter method */
        System.out.println(myCourse.getFaculty().getPosition());
    }
}