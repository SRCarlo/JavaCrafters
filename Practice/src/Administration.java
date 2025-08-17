public class Administration {
	public CollegeStudent getStudent() {

		if (Math.random() > 0.5) {
			return new CollegeStudent("Ninja", "Computer Science", 3);
		} else {
			return new GraduatedStudent("Cyberia", "Robotics Engineering", 4, 9.8, true);
		}
	}
}


