
public class Account {
	protected int accno;
	protected String name;

	public Account(int accno, String name) {
		this.accno = accno;
		this.name = name;
	}

	public void print() {
		System.out.println("Account Number : " + accno + ".");
		System.out.println("Name : " + name + ".");
	}
}
