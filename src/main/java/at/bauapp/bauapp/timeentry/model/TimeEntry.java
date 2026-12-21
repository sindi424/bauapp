package at.bauapp.bauapp.timeentry.model;

import at.bauapp.bauapp.project.model.Project;
import jakarta.persistence.*;
import at.bauapp.bauapp.worker.model.Worker;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class TimeEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "worker_id")
    private Worker worker;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id")
    private Project project;

    @Column(nullable = false)
    private LocalDate workDate;

    @Column(nullable = false)
    private BigDecimal hours;

    private String note;


    protected TimeEntry() {
    }

    public TimeEntry(Worker worker, Project project, LocalDate workDate, BigDecimal hours, String note) {
        this.worker = worker;
        this.project = project;
        this.workDate = workDate;
        this.hours = hours;
        this.note = note;
    }

    public Long getId() { return id; }
    public Worker getWorker() { return worker; }
    public Project getProject() { return project; }
    public LocalDate getWorkDate() { return workDate; }
    public BigDecimal getHours() { return hours; }
    public String getNote() { return note; }





}
