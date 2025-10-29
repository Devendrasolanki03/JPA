package InfoBeans.Ass01;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Integer id;

    private String name;
    private Integer age;
    private String disease;

    @Temporal(TemporalType.DATE)
    private Date admissionDate;

    // Constructors
    public Patient() {}

    public Patient(String name, Integer age, String disease, Date admissionDate) {
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.admissionDate = admissionDate;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getDisease() { return disease; }
    public void setDisease(String disease) { this.disease = disease; }

    public Date getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(Date admissionDate) { this.admissionDate = admissionDate; }

    @Override
    public String toString() {
        return "Patient [ID=" + id + ", Name=" + name + ", Age=" + age +
                ", Disease=" + disease + ", AdmissionDate=" + admissionDate + "]";
    }
}