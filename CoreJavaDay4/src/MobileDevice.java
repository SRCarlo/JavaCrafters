
public class MobileDevice {
	private String brandName;
	private String modelName;
	private int batteryCapacityValue;
	private int priceValue;

	public MobileDevice(String brand, String model, int batteryCapacity, int price) {
		brandName = brand;
		modelName = model;
		batteryCapacityValue = batteryCapacity;
		priceValue = price;
	}

	public String getBrand() {
		return brandName;
	}

	public void setBrand(String brand) {
		brandName = brand;
	}

	public String getModel() {
		return modelName;
	}

	public void setModel(String model) {
		modelName = model;
	}

	public int getBatteryCapacity() {
		return batteryCapacityValue;
	}

	public void setBatteryCapacity(int batteryCapacity) {
		batteryCapacityValue = batteryCapacity;
	}

	public int getPrice() {
		return priceValue;
	}

	public void setPrice(int price) {
		priceValue = price;
	}

	public void displayDeviceDetails() {
		System.out.println("Brand: " + brandName);
		System.out.println("Model: " + modelName);
		System.out.println("Battery Capacity: " + batteryCapacityValue + " mAh");
		System.out.println("Price: " + priceValue);

	}

	@Override
	public String toString() {
		return "MobileDevice [BrandName=" + brandName + ", ModelName=" + modelName + ", BatteryCapacityValue="
				+ batteryCapacityValue + ",PiceValue=" + priceValue + "].";
	}
	
	

}
