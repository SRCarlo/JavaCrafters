
public class Cricketer extends Ex_1Players {
	private String role;

	public Cricketer(String name, int age, String role) {
		super(name, age);
		this.role = role;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "Cricketer" + "Name is : " + getName() + "\nAge is : " + getAge() + "\nRole is : " + role + ".";
	}
}
