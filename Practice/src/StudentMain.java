
public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student[] stud = new Student[5];
		stud[0] = new Student(1, "Tom", 89.9f);
		stud[1] = new Student(2, "Naoe", 88f);
		stud[2] = new Student(3, "Joker", 91.2f);
		stud[3] = new Student(4, "Ninja", 94.3f);
		stud[4] = new Student(5, "Shadow", 97.7f);

		for (Student student : stud) {
			System.out.println("-----------------------");
			System.out.println(student);
		}

		float sum = 0;
		for (Student student : stud) {
			sum = sum + student.getPercentage();
		}
		System.out.println("---------------------------------");
		float avgPercentage = sum / stud.length;
		System.out.println("Average Percentage : " + avgPercentage + ".");
	}

}
