package com.erp.orgReg.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrgRegDto {

    // Organization

    private Long orgId;

    private String orgName;

    private String orgAddress;

    private String registrationNo;

    private String comments;

    private LocalDate joiningDate;

    private BigDecimal subscriptionCost;

    private Integer subscriptionPeriod;

    private String orgType;

    private String status;

    private LocalDate endDate;

    // Login Details

    private String username;

    private String password;

    private String email;

    private String mobileNumber;

}