package com.example.demo.Entity;




import java.util.List;

import com.example.demo.Util.AuditColumns;
import com.example.demo.Util.PRStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "pr_header")
public class PRHeader extends AuditColumns {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String prNumber;

    private String description;

    private Long requesterId;

    private String department;

    private Long preferredVendorId;

    private Double estimatedTotal;

    private Double tax;

    private String paymentTerms;

    @Enumerated(EnumType.STRING)
    private PRStatus status;

    @OneToMany(mappedBy = "prHeader",
            cascade = CascadeType.ALL)
    private List<PRLine> prLines;

    public Long getId() {
        return id;
    }

    public String getPrNumber() {
        return prNumber;
    }

    public void setPrNumber(String prNumber) {
        this.prNumber = prNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getRequesterId() {
        return requesterId;
    }

    public void setRequesterId(Long requesterId) {
        this.requesterId = requesterId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Long getPreferredVendorId() {
        return preferredVendorId;
    }

    public void setPreferredVendorId(Long preferredVendorId) {
        this.preferredVendorId = preferredVendorId;
    }

    public Double getEstimatedTotal() {
        return estimatedTotal;
    }

    public void setEstimatedTotal(Double estimatedTotal) {
        this.estimatedTotal = estimatedTotal;
    }

    public Double getTax() {
        return tax;
    }

    public void setTax(Double tax) {
        this.tax = tax;
    }

    public String getPaymentTerms() {
        return paymentTerms;
    }

    public void setPaymentTerms(String paymentTerms) {
        this.paymentTerms = paymentTerms;
    }

    public PRStatus getStatus() {
        return status;
    }

    public void setStatus(PRStatus status) {
        this.status = status;
    }

    public List<PRLine> getPrLines() {
        return prLines;
    }

    public void setPrLines(List<PRLine> prLines) {
        this.prLines = prLines;
    }
}