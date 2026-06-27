package com.erp.orgReg.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "organizations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrgRegEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "org_id")
    private Long orgId;

    @Column(name = "org_name")
    private String orgName;

    @Column(name = "org_address")
    private String orgAddress;

    @Column(name = "registration_no")
    private String registrationNo;

    private String comments;

    @Column(name = "joining_date")
    private LocalDate joiningDate;

    @Column(name = "subscription_cost")
    private BigDecimal subscriptionCost;

    @Column(name = "subscription_period")
    private Integer subscriptionPeriod;

    @Column(name = "org_type")
    private String orgType;

    private String status;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

}