public class Person {
    public String fullName;
    public String email;

    public Person(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }
    public String toString() {
        return fullName+ " " +email;
    }
}
