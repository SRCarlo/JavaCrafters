import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.Iterator;

public class SimpleCollection {

	public static void main(String[] args) {
// TODO Auto-generated method stub

// List

		System.out.println("List\n");
		Integer i1 = 30;
		Integer i2 = 20;

		List<Integer> list = new ArrayList<>();
		list.add(i1);
		list.add(i2);
		list.add(15);
		list.add(18);
		list.add(12);
		list.add(49);

		System.out.println(list);

		list.remove(i2);
		System.out.println(list);

		List<Student> students = new ArrayList<>();
		Student s1 = new Student(101, "Naoe", 74);

		students.add(s1);
		students.add(new Student(102, "Joker", 72));

		System.out.println(students);

		Iterator<Student> s = students.iterator();
		while (s.hasNext()) {
			System.out.println(s.next());
		}
		System.out.println();
		System.out.println("_________________________________\n");

// String

		System.out.println("String");
		Set<String> set = new HashSet<>();

		String str1 = "ABC";
		String str2 = "DEF";

		set.add(str1);
		set.add(str2);
		set.add("GHI");

		System.out.println(set);

		set.remove("GHI");
		System.out.println(set);

		Set<String> skillset = new HashSet<>();
		skillset.add(str1);
		skillset.add(str2);
		skillset.add("PQR");
		skillset.add("QWE");
		skillset.add("RTY");
		skillset.add("UIO");

		System.out.println(skillset);
		skillset.remove("PQR");

		Iterator<String> i = skillset.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
		}
		System.out.println();
		System.out.println("_________________________________\n");

// Queue

		System.out.println("Queue");
		Queue<String> names = new PriorityQueue<>();

		names.add("Cyber");
		names.add("Tom");
		names.add("Joy");
		names.add("Troy");

		System.out.println(names);
		names.remove("Troy");

		Iterator<String> j = names.iterator();
		while (j.hasNext()) {
			System.out.println(j.next());
		}
		System.out.println();

// Map

		System.out.println("Map");
		Map<String, String> login = new HashMap<>();
		login.put("Naoe", "Pass@123");
		login.put("Cyber", "Pass@789");
		login.put("Naoe", "Pass@098");

		System.out.println(login);

		System.out.println("Password is " + login.get("Naoe"));

		Map<Integer, String> studentList = new HashMap<>();

		studentList.put(1, "Cyber");
		studentList.put(2, "Joker");
		studentList.put(3, "Naoe");

		System.out.println(studentList);

		System.out.println("Student name : " + studentList.get(2));

		System.out.println();
		System.out.println("_________________________________\n");

// Stack
		
		System.out.println("Stack");

		Stack<Integer> numstack = new Stack<>();
		numstack.push(10);
		numstack.push(20);
		numstack.push(30);
		numstack.push(40);
		numstack.push(50);
		numstack.push(60);

		System.out.println(numstack);

		numstack.pop();
		System.out.println(numstack);
		System.out.println("On top of stack : " + numstack.peek());

		int lastPopped = 0;
		while (!numstack.isEmpty()) {
			lastPopped = numstack.pop();
		}

		System.out.println("Last popped element: " + lastPopped);
		System.out.println("_________________________________\n");

	}

}
