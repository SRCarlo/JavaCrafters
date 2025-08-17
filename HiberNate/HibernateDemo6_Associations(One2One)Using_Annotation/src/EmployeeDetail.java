import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@Entity
@Table(name = "hib_empdetail")
public class EmployeeDetail {
    @Id
    @Column(name = "eid")
    private Long employeeeid;

    @Column(name = "street", length = 20)
    private String street;

    @Column(name = "city", length = 20)
    private String city;

    @Column(name = "state", length = 20)
    private String state;

    @Column(name = "country", length = 20)
    private String country;

    @OneToOne
    @PrimaryKeyJoinColumn
    private Employee employee;

    public EmployeeDetail() {
    }

    public EmployeeDetail(Long employeeeid, String street, String city, String state, String country) {
        this.employeeeid = employeeeid;
        this.street = street;
        this.city = city;
        this.state = state;
        this.country = country;
    }

    public Long getEmployeeeid() {
        return employeeeid;
    }

    public void setEmployeeeid(Long employeeeid) {
        this.employeeeid = employeeeid;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    @Override
    public String toString() {
        return "EmployeeDetail [employeeeid=" + employeeeid + ", street=" + street + ", city=" + city + ", state="
                + state + ", country=" + country + "]";
    }
}
