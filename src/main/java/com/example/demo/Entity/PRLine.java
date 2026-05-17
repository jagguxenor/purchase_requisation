
package com.example.demo.Entity;

import java.time.LocalDate;

import com.example.demo.Util.AuditColumns;
import com.example.demo.Util.PRStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "pr_line")
public class PRLine extends AuditColumns {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String item;

    private String description;

    private Integer quantity;

    private Double unitCost;

    private Double totalCost;

    private LocalDate needByDate;

    @Enumerated(EnumType.STRING)
    private PRStatus status;

    @ManyToOne
    @JoinColumn(name = "pr_id")
    private PRHeader prHeader;

    public Long getId() {
        return id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(Double unitCost) {
        this.unitCost = unitCost;
    }

    public Double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(Double totalCost) {
        this.totalCost = totalCost;
    }

    public LocalDate getNeedByDate() {
        return needByDate;
    }

    public void setNeedByDate(LocalDate needByDate) {
        this.needByDate = needByDate;
    }

    public PRStatus getStatus() {
        return status;
    }

    public void setStatus(PRStatus status) {
        this.status = status;
    }

    public PRHeader getPrHeader() {
        return prHeader;
    }

    public void setPrHeader(PRHeader prHeader) {
        this.prHeader = prHeader;
    }
}