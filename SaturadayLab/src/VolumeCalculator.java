
class VolumeCalculator {
	private double volumeCylinder;
	private int volumeCuboid;
	private double PI = 3.14;

	public VolumeCalculator(double radius, double height) {
		this.volumeCylinder = PI * radius * radius * height;
	}

	public VolumeCalculator(int length, int breadth, int height) {
		this.volumeCuboid = length * breadth * height;
	}

	public double getVolumeCylinder() {
		return volumeCylinder;
	}

	public void setVolumeCylinder(double radius, double height) {
		this.volumeCylinder = PI * radius * radius * height;
	}

	public int getVolumeCuboid() {
		return volumeCuboid;
	}

	public void setVolumeCuboid(int length, int breadth, int height) {
		this.volumeCuboid = length * breadth * height;
	}

	public void displayCylinderVolume() {
		System.out.println("The volume of the cylinder is: " + getVolumeCylinder()+".");
	}

	public void displayCuboidVolume() {
		System.out.println("The volume of the cuboid is: " + getVolumeCuboid()+".");
	}

	@Override
	public String toString() {
		return "VolumeCalculator [volumeCylinder=" + volumeCylinder + ", volumeCuboid=" + volumeCuboid + "]";
	}

}
