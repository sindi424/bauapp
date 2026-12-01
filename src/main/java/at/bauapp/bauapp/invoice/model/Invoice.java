package at.bauapp.bauapp.invoice.model;

import at.bauapp.bauapp.project.model.Project;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String invoiceNumber;

    @Column(nullable = false)
    private LocalDate invoiceDate;
    @Column(nullable = false)
    private Integer paymentTermDays;
    @Column(nullable = false)
    private LocalDate dueDate;
    @Column(nullable = false)
    private String clientName;
    private String clientAddress;
    private String serviceLocation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvoiceStatus status;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("lineNumber")
    private List<InvoiceLine> invoiceLines = new ArrayList<>();


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;

    protected Invoice() {
    }

    public Invoice(String invoiceNumber, LocalDate invoiceDate, Integer paymentTermDays,
                   String clientName, String clientAddress, String serviceLocation, Project project) {
        this.invoiceNumber = invoiceNumber;
        this.invoiceDate = invoiceDate;
        this.paymentTermDays = paymentTermDays;
        this.dueDate = invoiceDate.plusDays(paymentTermDays);  // e.g. 01.11. + 10 days = 11.11.
        this.clientName = clientName;
        this.clientAddress = clientAddress;
        this.serviceLocation = serviceLocation;
        this.project = project;
        this.status = InvoiceStatus.ISSUED;                     // final right away (simple version)
    }



}
