
public class MyDateMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Default Constructor 
		//MyDate date = new MyDate();
		
		//Parameterized Constructor
		MyDate date = new MyDate(27,10,2001);
		date.displayDate();
		System.out.println(date.getDay());
		System.out.println(date.getMonth());
		System.out.println(date.getYear());

	}

}
