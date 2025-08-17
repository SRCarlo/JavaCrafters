
public class WageEmployee extends Employee {
	private int hours;
	private float rate;

	public WageEmployee() {
		super();
		this.hours = 0;
		this.rate = 0.0f;
	}

	public WageEmployee(String name, int id, int hours, float rate) {
		super(name, id);
		this.hours = hours;
		this.rate = rate;
	}

	public int getHours() {
		return hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}

	public float getRate() {
		return rate;
	}

	public void setRate(float rate) {
		this.rate = rate;
	}

	@Override
	public double calculateSalary() {
		return hours * rate;
	}

	@Override
	public String toString() {
		return "WageEmployee" + "Name is : " + getName() + "\nId is : " + getId() + "\nHours is : " + hours
				+ "\nRate is :" + rate + "\nSalary is : " + calculateSalary() + ".";
	}
}
