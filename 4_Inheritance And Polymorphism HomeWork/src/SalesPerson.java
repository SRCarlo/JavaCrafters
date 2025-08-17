
public class SalesPerson extends WageEmployee {
	private int sales;
	private float commission;

	public SalesPerson() {
		super();
		this.sales = 0;
		this.commission = 0.0f;
	}

	public SalesPerson(String name, int id, int hours, float rate, int sales, float commission) {
		super(name, id, hours, rate);
		this.sales = sales;
		this.commission = commission;
	}

	public int getSales() {
		return sales;
	}

	public void setSales(int sales) {
		this.sales = sales;
	}

	public float getCommission() {
		return commission;
	}

	public void setCommission(float commission) {
		this.commission = commission;
	}

	@Override
	public double calculateSalary() {
		return super.calculateSalary() + (sales * commission);
	}

	@Override
	public String toString() {
		return "SalesPerson" + "Name is : " + getName() + "\nId is : " + getId() + "\nHours is : " + getHours()
				+ "\nRate is : " + getRate() + "\nSales is : " + sales + "\nCommission is : " + commission
				+ "\nTotal salary is : " + calculateSalary() + ".";
	}
}
