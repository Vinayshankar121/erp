package com.erp.orgReg.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.erp.orgReg.dto.OrgDetailsDto;
import com.erp.orgReg.dto.OrgRegDto;
import com.erp.orgReg.entity.OrgRegEntity;
import com.erp.orgReg.service.OrgRegService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/org")
@CrossOrigin("*")
@RequiredArgsConstructor
public class OrgRegController {

    private final OrgRegService orgRegService;

    @PostMapping("/register")
    public OrgRegDto registerOrganization(@RequestBody OrgRegDto dto) {
        return orgRegService.registerOrganization(dto);
    }

    @GetMapping("/next-id")
    public Long getNextOrganizationId() {
        return orgRegService.getNextOrganizationId();
    }

    @GetMapping("/all")
    public List<OrgDetailsDto> getAllOrganizations() {
        return orgRegService.getAllOrganizations();
    }

    @GetMapping("/details/{orgId}")
    public OrgDetailsDto getOrganizationById(@PathVariable Long orgId) {
        return orgRegService.getOrganizationById(orgId);
    }

    @PutMapping("/update/{orgId}")
    public OrgRegDto updateOrganization(@PathVariable Long orgId, @RequestBody OrgRegDto dto) {
        return orgRegService.updateOrganization(orgId, dto);
    }

    @DeleteMapping("/delete/{orgId}")
    public String deleteOrganization(@PathVariable Long orgId) {
        orgRegService.deleteOrganization(orgId);
        return "Organization deleted successfully";
    }

    @PatchMapping("/changeStatus/{orgId}/{status}")
    public OrgRegEntity changeStatus(@PathVariable Long orgId, @PathVariable String status) {
        return orgRegService.changeStatus(orgId, status);
    }
}