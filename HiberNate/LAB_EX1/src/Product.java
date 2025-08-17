import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Products")
public class Product {
	@Id
	private int code;

	@Column(name = "name", length = 10)
	private String name;

	@Column(name = "price", length = 10)
	private double price;

	@Column(name = "brand", length = 10)
	private String brand;

	@Column(name = "manufacturing_date")
	@Temporal(TemporalType.DATE)
	private Date manufacturingDate;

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
