package at.bauapp.bauapp.project.model;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;


    private String client;


    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectStatus status;


    private LocalDate startDate;

    private BigDecimal budget;

    protected Project() {
    }

    public Project(String name, String client, String address, ProjectStatus status, LocalDate startDate, BigDecimal budget) {
        this.name = name;
        this.client = client;
        this.status = status;
        this.address = address;
        this.startDate = startDate;
        this.budget = budget;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getClient() {
        return client;
    }

    public String getAddress() {
        return address;
    }


    public ProjectStatus getStatus() {
        return status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public BigDecimal getBudget() {
        return budget;
    }


    public void update(String name, String client, String address,
                       ProjectStatus status, LocalDate startDate, BigDecimal budget) {
        this.name = name;
        this.client = client;
        this.address = address;
        this.status = status;
        this.startDate = startDate;
        this.budget = budget;
    }
}
