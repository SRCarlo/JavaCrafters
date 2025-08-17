
public class Vehicle implements Loan, Insurance {
	private int vehicleNo;
	private String modelName;
	private String vehicleType;
	private double price;

	public Vehicle() {

	}

	public Vehicle(int vehicleNo, String modelName, String vehicleType, double price) {

		this.vehicleNo = vehicleNo;
		this.modelName = modelName;
		this.vehicleType = vehicleType;
		this.price = price;
	}

	public int getVehicleNo() {
		return vehicleNo;
	}

	public void setVehicleNo(int vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Vehicle [vehicleNo=" + vehicleNo + ", modelName=" + modelName + ", vehicleType=" + vehicleType
				+ ", price=" + price + "]";
	}

	@Override
	public double takeInsurance() {
		// TODO Auto-generated method stub

		if (price <= 150000) {
			return 4000;
		} else if (price >= 150000 && price <= 300000) {
			return 4500;
		} else if (price > 300000) {
			return 60000;
		}

		return 0;
	}

	@Override
	public double issueLoan() {
		// TODO Auto-generated method stub
		if (vehicleType.equals("4 wheeler")) {
			return price * 0.75;
		} else if (vehicleType.equals("3 wheeler")) {
			return price * 0.70;
		} else if (vehicleType.equals("2 wheeler")) {
			return price * 0.60;
		}
		return 0;
	}

}
