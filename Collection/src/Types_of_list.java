import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Types_of_list {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		System.out.println(list);
		
		List<String> list1 = Arrays.asList("mon","sun","tue");
		System.out.println(list1);
		
		String[] array = {"Apple","Banana","Cherry"};
		List<String> list2 = Arrays.asList(array);
		System.out.println(list2);
		//list2.add("Mango"); // It Gives An Exception
		List<Integer> list3 = List.of(1,2,3);
		System.out.println(list3);
	}

}
