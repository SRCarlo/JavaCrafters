import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

@Entity
@Table(name = "Emp101")
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Employee {
    @Id
    @Column(name = "eid", length = 20)
    int eid;

    @Column(name = "ename", length = 30)
    String ename;

    @Column(name = "esal", length = 10)
    int esal;

    public Employee() {
        super();
    }

    public Employee(int eid, String ename, int esal) {
        this.eid = eid;
        this.ename = ename;
        this.esal = esal;
    }

    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public int getEsal() {
        return esal;
    }

    public void setEsal(int esal) {
        this.esal = esal;
    }

    @Override
    public String toString() {
        return "Employee [eid=" + eid + ", ename=" + ename + ", esal=" + esal + "]";
    }
}
