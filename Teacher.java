public class Teacher extends Person {
    String id;
    String title;

    public Teacher(String fullName, String email, String id, String title) {
        super(fullName, email);
        this.id = id;
        this.title = title;
    }

    public String toString() {
        return "Teacher " + title+fullName+"ID "+id+"Email " +email;
    }
}
