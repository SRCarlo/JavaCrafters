
public class MyApp {
	public void myMethod() throws AgeException {
		int age = 17;
		if (age >= 18)
			System.out.println("CORRECT..........");
		else
			throw new AgeException("Age Can't less than 18.");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyApp m = new MyApp();
		try {
			m.myMethod();
		} catch (AgeException e) {
			System.err.println(e);
		}

	}

}
