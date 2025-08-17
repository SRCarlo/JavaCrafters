import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortDemo {
	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("India");
		list.add("Japan");
		list.add("Korea");
		list.add("Narway");
		list.add("America");
		System.out.println("UnSorted List :........");
		System.out.println(list);
		System.out.println("Sorted List :........");
		Collections.sort(list);
		System.out.println(list);
	}

}
