
public class Chair {

	private String materialType;
	private String colorName;
	private int chairheight;
	private int chairweight;

	public Chair(String material, String color, int height, int weight) {
		materialType = material;
		colorName = color;
		chairheight = height;
		chairweight = weight;
	}

	public String getMaterial() {
		return materialType;
	}

	public void setMaterial(String material) {
		materialType = material;
	}

	public String getColor() {
		return colorName;
	}

	public void setColor(String color) {
		colorName = color;
	}

	public int getHeight() {
		return chairheight;
	}

	public void setHeight(int height) {
		chairheight = height;
	}

	public int getWeight() {
		return chairweight;
	}

	public void setWeight(int weight) {
		chairweight = weight;
	}

	public void displayChairDetails() {
		System.out.println("Material: " + materialType);
		System.out.println("Color: " + colorName);
		System.out.println("Height: " + chairheight + " cm");
		System.out.println("Weight: " + chairweight + " grams");
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Chair Details : \n Material : " + materialType + "\n Color : " + colorName + "\n Height : "
				+ chairheight + "cm" + "\n Wight : " + chairweight + "grams" + ".";
	}

}
