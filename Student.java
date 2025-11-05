public class Student extends Person{
    String id;
    public Student(String fullName, String email, String id) {
        super(fullName, email);
        this.id = id;
    }
    public String getId() {
        return id;
    }
    public String toString() {
        return "Student " + fullName + "ID " +id + "email " +email;
    }
}
