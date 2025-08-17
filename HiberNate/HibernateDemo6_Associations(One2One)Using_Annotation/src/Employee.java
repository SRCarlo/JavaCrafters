import java.sql.Date;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "hib_emp")
public class Employee {
    @Id
    @Column(name = "eid")
    private Long employeeeid;

    @Column(name = "fname", length = 15)
    private String firstname;

    @Column(name = "lname", length = 15)
    private String lastname;

    @Column(name = "bdate")
    private Date birthDate;

    @Column(name = "cellphone", length = 20)
    private String cellphone;

    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL)
    private EmployeeDetail employeeDetail;

    public Employee() {
    }

    public Employee(Long employeeeid, String firstname, String lastname, Date birthDate, String cellphone, EmployeeDetail employeeDetail) {
        this.employeeeid = employeeeid;
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthDate = birthDate;
        this.cellphone = cellphone;
        this.employeeDetail = employeeDetail;
    }

    public Long getEmployeeeid() {
        return employeeeid;
    }

    public void setEmployeeeid(Long employeeeid) {
        this.employeeeid = employeeeid;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getCellphone() {
        return cellphone;
    }

    public void setCellphone(String cellphone) {
        this.cellphone = cellphone;
    }

    public EmployeeDetail getEmployeeDetail() {
        return employeeDetail;
    }

    public void setEmployeeDetail(EmployeeDetail employeeDetail) {
        this.employeeDetail = employeeDetail;
    }

    @Override
    public String toString() {
        return "Employee [employeeeid=" + employeeeid + ", firstname=" + firstname + ", lastname=" + lastname
                + ", birthDate=" + birthDate + ", cellphone=" + cellphone + ", employeeDetail=" + employeeDetail + "]";
    }
}
