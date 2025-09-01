package com.ids.demo_project.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
public class TransactionModel {

    @Id
    private Long id;

    @Column(name = "product_id")
    private String productID;

    @Column(name = "product_name")
    private String productName;

    private String amount;

    @Column(name = "customer_name")
    private String customerName;

    private Integer status;

    @Column(name = "transaction_date")
    private LocalDateTime transactionDate;

    @Column(name = "create_by")
    private String createBy;

    @Column(name = "create_on")
    private LocalDateTime createOn;

}
