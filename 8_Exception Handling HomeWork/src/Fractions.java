
public class Fractions {

	private int numerator;
	private int denominator;

	public Fractions(int numerator, int denominator) {
	        if (denominator == 0) {
	            throw new ArithmeticException("Denominator cannot be zero.");
	        }
	        this.numerator = numerator;
	        this.denominator = denominator;
	    }

	@Override
	public String toString() {
		return numerator + "/" + denominator;
	}
}
