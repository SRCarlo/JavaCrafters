
public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Student Details........... ");
		Student std = new Student("S1", "Ninja", "Tokyo");
		std.display();
		System.out.println("--------------------------------------------");
		
		char ABCInstitute='y';
		Student stud;
		
		if(ABCInstitute=='y') {
			stud=new Student("S01","Ninja","Kochi");
		}
		else if(ABCInstitute=='n'){
			String collegeName="Other College";
			stud=new Student("S02","Joker","Goa",collegeName);
		}
		else {
			System.out.println("Wrong Input............");
			return;
		}
		stud.display();
		
		

	}

}
