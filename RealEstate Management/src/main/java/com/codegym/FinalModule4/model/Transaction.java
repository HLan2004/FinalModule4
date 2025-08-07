package com.codegym.FinalModule4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "transaction")
public class Transaction {

    @Id
    @Pattern(regexp = "^MGD-\\d{4}$", message = "Transaction ID must follow the format MGD-XXXX")
    private String transactionId;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    @NotNull(message = "Customer is required")
    private Customer customer;

    @NotBlank(message = "Service type is required")
    private String serviceType;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Transaction date is required")
    @Future(message = "Transaction date must be in the future")
    private LocalDate transactionDate;

    @NotNull(message = "Price is required")
    @Min(value = 500001, message = "Price must be greater than 500,000")
    private Double price;

    @NotNull(message = "Area is required")
    @Min(value = 21, message = "Area must be greater than 20")
    private Double area;

    public Transaction() {}

    public Transaction(String transactionId, Customer customer, String serviceType, LocalDate transactionDate, Double price, Double area) {
        this.transactionId = transactionId;
        this.customer = customer;
        this.serviceType = serviceType;
        this.transactionDate = transactionDate;
        this.price = price;
        this.area = area;
    }

    // Getters and Setters

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getArea() {
        return area;
    }

    public void setArea(Double area) {
        this.area = area;
    }
}
