
public class VolumnCalculatorMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double cylinderRadius = 5.0;
		double cylinderHeight = 10.0;

		int cuboidLength = 4;
		int cuboidBreadth = 5;
		int cuboidHeight = 6;

		VolumeCalculator cylinderCalculator = new VolumeCalculator(cylinderRadius, cylinderHeight);
		cylinderCalculator.displayCylinderVolume();
		System.out.println("----------------------------------------");

		VolumeCalculator cuboidCalculator = new VolumeCalculator(cuboidLength, cuboidBreadth, cuboidHeight);
		cuboidCalculator.displayCuboidVolume();
	}
}
