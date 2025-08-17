
public class AgeException extends Exception {
	private String message;

	AgeException(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return message;
	}

}
