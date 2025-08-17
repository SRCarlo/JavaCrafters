
public class Ex_1Players {
	private String name;
	private int age;

	public Ex_1Players(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Player" + "Name is :" + name + "." + "\nAge is : " + age + ".";
	}
}
