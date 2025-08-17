
public class Java {
	protected String topic;
	protected int totalhours;

	public Java(String topic, int totalhours) {
		this.topic = topic;
		this.totalhours = totalhours;
	}

	public void print() {
		System.out.println("Topic: " + topic + ".");
		System.out.println("Total Hours: " + totalhours + ".");
	}
}
