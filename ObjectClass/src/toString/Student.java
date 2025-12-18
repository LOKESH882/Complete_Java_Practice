package toString;

public class Student {
    int rollNo;
    String name;
    double marks;

    public Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student [rollNo=" + rollNo + ", name=" + name + ", marks=" + marks + "]";
    }

    public static void main(String[] args) {
        Student s1 = new Student(1, "Amit", 87.5);
        System.out.println(s1);
    }
}
