
public class Students {
	private String name;
	private int rollNo;
	private MyDate birthDate;
	private MyDate joinDate;
	private Sports sports;

	public Students(String name, int rollNo, MyDate birthDate, MyDate joinDate, Sports sports) {
		this.name = name;
		this.rollNo = rollNo;
		this.birthDate = birthDate;
		this.joinDate = joinDate;
		this.sports = sports;
	}

	public Sports getSports() {
		return sports;
	}

	public void setSports(Sports sports) {
		this.sports = sports;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public MyDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(MyDate birthDate) {
		this.birthDate = birthDate;
	}

	public MyDate getJoinDate() {
		return joinDate;
	}

	public void setJoinDate(MyDate joinDate) {
		this.joinDate = joinDate;
	}

	@Override
	public String toString() {
		return "Students Name " + name + "." + "\nRoll No is : " + rollNo + "." + "\nBirth Date is : " + birthDate
				+ "\nJoin Date is : " + joinDate + "\nSports Details......." + "\n" + sports;
	}

}
