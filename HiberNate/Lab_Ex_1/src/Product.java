import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "Product1")
public class Product {
	@Id
	private int code;
	private String name;
	private double price;
	private String brand;

	@Temporal(TemporalType.DATE)
	@Column(name = "Manufacture_Date")
	private Date manufacturingDate;

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Product(int code, String name, double price, String brand, Date manufacturingDate) {
		super();
		this.code = code;
		this.name = name;
		this.price = price;
		this.brand = brand;
		this.manufacturingDate = manufacturingDate;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public Date getManufacturingDate() {
		return manufacturingDate;
	}

	public void setManufacturingDate(Date manufacturingDate) {
		this.manufacturingDate = manufacturingDate;
	}

	@Override
	public String toString() {
		return "Product [code=" + code + ", name=" + name + ", price=" + price + ", brand=" + brand
				+ ", manufacturingDate=" + manufacturingDate + "]";
	}

}
