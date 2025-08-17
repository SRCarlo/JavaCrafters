
public class MobileDeviceMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MobileDevice device1 = new MobileDevice("Samsung", "Galaxy S23", 4000, 99999);
		device1.displayDeviceDetails();
		System.out.println("\n---------------------------------");

		MobileDevice device2 = new MobileDevice("Apple", "iPhone 16", 3095, 99999);
		device2.displayDeviceDetails();
		System.out.println("\n---------------------------------");

		device1.setBrand("Google");
		device1.setModel("Pixel 9");
		device1.setBatteryCapacity(4600);
		device1.setPrice(59999); 

		System.out.println("\nUpdated Device 1 Details:");
		device1.displayDeviceDetails();
		System.out.println("\n---------------------------------");
		
		System.out.println(device1);


	}

}
