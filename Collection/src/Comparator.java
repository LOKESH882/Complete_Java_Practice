import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Comparator {

	public static void main(String[] args) {
		List<Integer> list1 = new ArrayList<>();
		list1.add(5);
		list1.add(3);
		list1.add(9);
		list1.sort((a,b)-> b-a);
		System.out.println(list1);
		
		List<String> fruits = Arrays.asList("Mango","Banana","Apple","Date");
		fruits.sort(null);
		System.out.println(fruits);
		fruits.sort((a,b)->b.length()-a.length());
		// Sort Based On Length in Ascending
		System.out.println(fruits);
		fruits.sort((a,b)->a.length() - b.length());
		System.out.println(fruits);
	}

}
