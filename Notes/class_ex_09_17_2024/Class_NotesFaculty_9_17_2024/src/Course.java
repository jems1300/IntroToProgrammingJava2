public class Course {
    private String title;
    private Faculty faculty; //<-- to refer to the class, make sure it has upper case F

    public Course() {
        title = "Programming Fundamentals 1";
        faculty = new Faculty();

    }

    public Course(String title, Faculty faculty) {
        this.title = title;
        this.faculty = new Faculty(faculty.getName(), faculty.getPosition());
            //This will get me both the faculty parameters
    }

    public String getTitle() {return title;}
    public Faculty getFaculty() {return new Faculty(this.faculty.getName(), this.faculty.getPosition());}
    public void setTitle(String title) {this.title = title;}
    public void setFaculty(Faculty faculty) {this.faculty = new Faculty(faculty.getName(), faculty.getPosition());}
}

