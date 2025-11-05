public class KLTN <T extends Student, V extends Person> implements Comparable<KLTN<T, V>> {
    public T student;
    public V supervisor;
    public String thesisName;

    public KLTN(T student, V supervisor, String thesisName) {
        this.student = student;
        this.supervisor = supervisor;
        this.thesisName = thesisName;
    }

    public String getThesisName() {
        return thesisName;
    }

    public int compareTo(KLTN<T, V> o) {
        return this.thesisName.compareToIgnoreCase(o.thesisName);
    }

    public String toString() {
        return "Thesis" + thesisName +" "+ student +" "+ supervisor;
    }
}
