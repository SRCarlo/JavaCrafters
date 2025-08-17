
public class Student {
	int rn;
	String nm;
	int mr;

	public Student(int rn, String nm, int mr) {

		this.rn = rn;
		this.nm = nm;
		this.mr = mr;

	}

	@Override
	public String toString() {
		return "Student [rn=" + rn + ", nm=" + nm + ", mr=" + mr + "]";
	}

}
