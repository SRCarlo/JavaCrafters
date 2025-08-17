
public class VehicleMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle auto = new Vehicle(1001, "Pagani Zonda R", "4 wheeler", 3000000);
		Vehicle auto1 = new Vehicle(2002, "Yamaha Niken", "3 wheeler", 1000000);
		Vehicle auto2 = new Vehicle(3003, "Ducati Penigale V4", "2 wheeler", 4000000);
		
		System.out.println("_______________________________________________________\n");
		System.out.println("Vehicle 1 ---Loan Amount: " + auto.issueLoan());
		System.out.println("Vehicle 1 ---Insurance is: " + auto.takeInsurance());
		System.out.println("_______________________________________________________\n");

		System.out.println("Vehicle 2 ---Loan Amount: " + auto1.issueLoan());
		System.out.println("Vehicle 2 ---Insurance is: " + auto1.takeInsurance());
		System.out.println("_______________________________________________________\n");

		System.out.println("Vehicle 3 ---Loan Amount: " + auto2.issueLoan());
		System.out.println("Vehicle 3 ---Insurance is: " + auto2.takeInsurance());
		System.out.println("_______________________________________________________\n");
	}

}
