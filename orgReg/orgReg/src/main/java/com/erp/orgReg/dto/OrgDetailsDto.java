package com.erp.orgReg.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrgDetailsDto {


    private Long orgId;
    private String orgName;
    private String orgAddress;
    private String registrationNo;
    private LocalDate joiningDate;
    private BigDecimal subscriptionCost;
    private Integer subscriptionPeriod;
    private String orgType;
    private String orgStatus;

    private Integer userId;
    private String username;
    private String email;
    private String mobileNumber;
    private String userStatus;
}
