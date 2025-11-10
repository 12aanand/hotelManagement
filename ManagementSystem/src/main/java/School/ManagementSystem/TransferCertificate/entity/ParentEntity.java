package School.ManagementSystem.TransferCertificate.entity;



import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;


import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "parents")
public class ParentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;
    private String relationship;
    private String address;
    private String contactNumber;


    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference  // 👈 tells Jackson to include this side
    private List<Student> students = new ArrayList<>();


    public ParentEntity() {}


    public ParentEntity(Long id, String name, String relationship, String address, String contactNumber) {
        this.id = id;
        this.name = name;
        this.relationship = relationship;
        this.address = address;
        this.contactNumber = contactNumber;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }


    public String getRelationship() { return relationship; }
    public void setRelationship(String relationship) { this.relationship = relationship; }


    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }


    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }


    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
}
