
public class FindReplaceMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] initialValues = { 100, 200, 350, 509, 600, 400, 999, 250, 888, 790 };
		FindReplace findReplace = new FindReplace(initialValues);

		System.out.println("*Original array:");
		findReplace.displayArray();
		System.out.println("\n--------------------------------------------------------\n");

		findReplace.replace(666, 5);

		System.out.println("*Array after replacement:");
		findReplace.displayArray();
		System.out.println("\n--------------------------------------------------------\n");
	}

}
