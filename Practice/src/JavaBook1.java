
class JavaBook1 extends Java {
	private String subtopic;
	private int hours;

	public JavaBook1(String topic, int totalhours, String subtopic, int hours) {
		super(topic, totalhours);
		this.subtopic = subtopic;
		this.hours = hours;
	}

	@Override
	public void print() {
		super.print();
		System.out.println("Subtopic: " + subtopic + ".");
		System.out.println("Hours: " + hours + ".");
	}
}
