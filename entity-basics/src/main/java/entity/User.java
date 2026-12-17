
package entity;

import converter.StageConverter;
import enums.Stage;
import enums.Status;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "user_sequence"
    )
    @SequenceGenerator(
            name = "user_sequence",
            sequenceName = "user_seq",
            allocationSize = 7
    )
    private Long id;


    @Column(
            name = "name",
            nullable = false,
            updatable = true
    )
    private String name;

    @Transient
    private String studentId;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Convert(converter = StageConverter.class)
    @Enumerated(EnumType.STRING)
    private Stage stage;

    @Embedded
    private Address homeAddress;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "dist", column = @Column(name = "office_dist")),
            @AttributeOverride(name = "state", column = @Column(name = "office_state"))
    })
    private Address officeAddress;

    public User(String name, Status status , Stage stage) {
        this.name = name;
        this.status = status;
        this.stage = stage;
    }

    public User(String name, Status status, Stage stage, Address homeAddress) {
        this.name = name;
        this.status = status;
        this.stage = stage;
        this.homeAddress = homeAddress;
    }

    public User() {
    }

    public Long getId() {
        return id;
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return id + "-" + name;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Address getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(Address homeAddress) {
        this.homeAddress = homeAddress;
    }

    public Address getOfficeAddress() {
        return officeAddress;
    }

    public void setOfficeAddress(Address officeAddress) {
        this.officeAddress = officeAddress;
    }
}
