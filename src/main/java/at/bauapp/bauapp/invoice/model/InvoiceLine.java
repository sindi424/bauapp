package at.bauapp.bauapp.invoice.model;

import at.bauapp.bauapp.project.model.Project;
import at.bauapp.bauapp.worker.model.Role;
import at.bauapp.bauapp.worker.model.Worker;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class InvoiceLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;

    @Column(nullable = false)
    private Integer lineNumber;

    @Column(nullable = false)
    private String description;

    @Column(columnDefinition = "text")
    private String details;

    @Column(nullable = false)
    private BigDecimal quantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Unit unit;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private BigDecimal vatRate;


    protected InvoiceLine() {
    }

    public InvoiceLine(Integer lineNumber, String description, String details, BigDecimal quantity, Unit unit, BigDecimal unitPrice, BigDecimal vatRate) {

        this.lineNumber = lineNumber;
        this.description = description;
        this.details = details;
        this.quantity = quantity;
        this.unit = unit;
        this.unitPrice = unitPrice;
        this.vatRate = vatRate;
    }

    void assignTo(Invoice invoice) {
        this.invoice = invoice;
    }

    public Long getId() { return id; }
    public Invoice getInvoice() { return invoice; }
    public Integer getLineNumber() { return lineNumber; }
    public String getDescription() { return description; }
    public String getDetails() { return details; }
    public BigDecimal getQuantity() { return quantity; }
    public Unit getUnit() { return unit; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public BigDecimal getVatRate() { return vatRate; }


}


