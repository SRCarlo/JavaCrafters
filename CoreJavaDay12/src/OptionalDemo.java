import java.util.Optional;

public class OptionalDemo {
	public static void main(String[] agrs) {
		String str = "Naoe";
		Optional<String> op = Optional.ofNullable(str);
		System.out.println(op);
		System.out.println("_____________________________________\n");

		if (op.isPresent()) {
			int len = str.length();
			System.out.println(len);
		} else
			System.out.println("String Not Present.....");

	}

}
