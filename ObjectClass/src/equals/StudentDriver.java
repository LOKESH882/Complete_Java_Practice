package equals;

class Student {
    int roll;
    String name;
    int age;

    Student(int roll, String name, int age) {
        this.roll = roll;
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (getClass() != obj.getClass())
            return false;

        Student s = (Student) obj;

        return roll == s.roll && name.equals(s.name) && age == s.age;
    }
}

public class StudentDriver {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Alice", 20);
        Student s2 = new Student(1, "Alice", 20);

        System.out.println(s1.equals(s2));  // true
    }
}
