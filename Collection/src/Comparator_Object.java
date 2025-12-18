import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Comparator_Object {

	public static void main(String[] args) {
		List<Student> students=new ArrayList<>();
		students.add(new Student("Lokesh",6.94));
		students.add(new Student("Vaibhav",6.30));
		students.add(new Student("Roshan",7.58));
		students.add(new Student("Suyash",6.30));
		
		Comparator<Student> comparator = Comparator.comparing(Student::getGpa).reversed().thenComparing(Student::getName);
		
		System.out.println(students.toString());
		
		students.sort(comparator);
		System.out.println(students.toString());
	}

}
