package at.bauapp.bauapp.worker.model;

import at.bauapp.bauapp.project.model.ProjectStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private BigDecimal hourlyRate;

    protected Worker() {
    }

    public Worker(String firstName, String lastName, Role role, BigDecimal hourlyRate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.hourlyRate = hourlyRate;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Role getRole() { return role; }
    public BigDecimal getHourlyRate() { return hourlyRate; }

    public void update(String firstName, String lastName, Role role, BigDecimal hourlyRate ) {
       this.firstName=firstName;
       this.lastName=lastName;
       this.role=role;
       this.hourlyRate=hourlyRate;
    }
}
