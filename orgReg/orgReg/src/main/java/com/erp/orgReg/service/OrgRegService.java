package com.erp.orgReg.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.erp.orgReg.dto.OrgDetailsDto;
import com.erp.orgReg.dto.OrgRegDto;
import com.erp.orgReg.entity.OrgRegEntity;
import com.erp.orgReg.entity.RoleEntity;
import com.erp.orgReg.entity.UserEntity;
import com.erp.orgReg.exception.ResourceNotFoundException;
import com.erp.orgReg.repository.OrgRegRepository;
import com.erp.orgReg.repository.RoleRepository;
import com.erp.orgReg.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrgRegService {

    private final OrgRegRepository orgRegRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public OrgRegDto registerOrganization(OrgRegDto dto) {
        if (orgRegRepository.existsByRegistrationNo(dto.getRegistrationNo())) {
            throw new RuntimeException("Registration Number Already Exists");
        }

        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username Already Exists");
        }

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email Already Exists");
        }

        OrgRegEntity org = new OrgRegEntity();
        org.setOrgName(dto.getOrgName());
        org.setOrgAddress(dto.getOrgAddress());
        org.setRegistrationNo(dto.getRegistrationNo());
        org.setComments(dto.getComments());
        org.setJoiningDate(dto.getJoiningDate());
        org.setSubscriptionCost(dto.getSubscriptionCost());
        org.setSubscriptionPeriod(dto.getSubscriptionPeriod());
        org.setOrgType(dto.getOrgType());
        org.setStatus(dto.getStatus() != null ? dto.getStatus() : "ACTIVE");
        org.setEndDate(dto.getEndDate());

        OrgRegEntity savedOrganization = orgRegRepository.save(org);

        RoleEntity role = roleRepository.findByRoleName("ADMIN")
                .orElseThrow(() -> new ResourceNotFoundException("ADMIN Role Not Found"));

        UserEntity user = new UserEntity();
        user.setOrganization(savedOrganization);
        user.setRole(role);
        user.setUsername(dto.getUsername());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setEmail(dto.getEmail());
        user.setMobileNumber(dto.getMobileNumber());
        user.setStatus("ACTIVE");
        userRepository.save(user);

        dto.setOrgId(savedOrganization.getOrgId());
        dto.setPassword(null);
        return dto;
    }

    public Long getNextOrganizationId() {
        Long max = orgRegRepository.findMaxOrgId();
        return (max == null ? 1L : max + 1L);
    }

    public List<OrgDetailsDto> getAllOrganizations() {
        List<OrgRegEntity> organizations = orgRegRepository.findAll();
        List<OrgDetailsDto> result = new ArrayList<>();

        for (OrgRegEntity org : organizations) {
            result.add(mapToOrgDetailsDto(org));
        }

        return result;
    }

    @Transactional
    public OrgRegDto updateOrganization(Long orgId, OrgRegDto dto) {
        OrgRegEntity org = orgRegRepository.findById(orgId)
                .orElseThrow(() -> new RuntimeException("Organization Not Found"));

        if (dto.getRegistrationNo() != null && !dto.getRegistrationNo().equals(org.getRegistrationNo())
                && orgRegRepository.existsByRegistrationNo(dto.getRegistrationNo())) {
            throw new RuntimeException("Registration Number Already Exists");
        }

        if (dto.getUsername() != null && !dto.getUsername().equals(getPrimaryUser(orgId).getUsername())
                && userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username Already Exists");
        }

        if (dto.getEmail() != null && !dto.getEmail().equals(getPrimaryUser(orgId).getEmail())
                && userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email Already Exists");
        }

        org.setOrgName(dto.getOrgName() != null ? dto.getOrgName() : org.getOrgName());
        org.setOrgAddress(dto.getOrgAddress() != null ? dto.getOrgAddress() : org.getOrgAddress());
        org.setRegistrationNo(dto.getRegistrationNo() != null ? dto.getRegistrationNo() : org.getRegistrationNo());
        org.setComments(dto.getComments() != null ? dto.getComments() : org.getComments());
        org.setJoiningDate(dto.getJoiningDate() != null ? dto.getJoiningDate() : org.getJoiningDate());
        org.setSubscriptionCost(dto.getSubscriptionCost() != null ? dto.getSubscriptionCost() : org.getSubscriptionCost());
        org.setSubscriptionPeriod(dto.getSubscriptionPeriod() != null ? dto.getSubscriptionPeriod() : org.getSubscriptionPeriod());
        org.setOrgType(dto.getOrgType() != null ? dto.getOrgType() : org.getOrgType());
        org.setStatus(dto.getStatus() != null ? dto.getStatus() : org.getStatus());
        org.setEndDate(dto.getEndDate() != null ? dto.getEndDate() : org.getEndDate());
        orgRegRepository.save(org);

        UserEntity user = getPrimaryUser(orgId);
        if (dto.getUsername() != null) {
            user.setUsername(dto.getUsername());
        }
        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());
        }
        if (dto.getMobileNumber() != null) {
            user.setMobileNumber(dto.getMobileNumber());
        }
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        }
        userRepository.save(user);

        dto.setOrgId(org.getOrgId());
        dto.setPassword(null);
        return dto;
    }

    @Transactional
    public void deleteOrganization(Long orgId) {
        OrgRegEntity org = orgRegRepository.findById(orgId)
                .orElseThrow(() -> new RuntimeException("Organization Not Found"));

        List<UserEntity> users = userRepository.findByOrganization_OrgId(orgId);
        if (!users.isEmpty()) {
            userRepository.deleteAll(users);
        }

        orgRegRepository.delete(org);
    }

    @Transactional
    public OrgRegEntity changeStatus(Long orgId, String status) {
        OrgRegEntity org = orgRegRepository.findById(orgId)
                .orElseThrow(() -> new RuntimeException("Organization Not Found"));

        org.setStatus(status);
        return orgRegRepository.save(org);
    }

    public OrgDetailsDto getOrganizationById(Long orgId) {
        OrgRegEntity org = orgRegRepository.findById(orgId)
                .orElseThrow(() -> new RuntimeException("Organization Not Found"));
        return mapToOrgDetailsDto(org);
    }

    private OrgDetailsDto mapToOrgDetailsDto(OrgRegEntity org) {
        OrgDetailsDto dto = new OrgDetailsDto();
        dto.setOrgId(org.getOrgId());
        dto.setOrgName(org.getOrgName());
        dto.setOrgAddress(org.getOrgAddress());
        dto.setRegistrationNo(org.getRegistrationNo());
        dto.setJoiningDate(org.getJoiningDate());
        dto.setSubscriptionCost(org.getSubscriptionCost());
        dto.setSubscriptionPeriod(org.getSubscriptionPeriod());
        dto.setOrgType(org.getOrgType());
        dto.setOrgStatus(org.getStatus());

        UserEntity user = getPrimaryUser(org.getOrgId());
        if (user != null) {
            dto.setUserId(user.getUserId());
            dto.setUsername(user.getUsername());
            dto.setEmail(user.getEmail());
            dto.setMobileNumber(user.getMobileNumber());
            dto.setUserStatus(user.getStatus());
        }

        return dto;
    }

    private UserEntity getPrimaryUser(Long orgId) {
        List<UserEntity> users = userRepository.findByOrganization_OrgId(orgId);
        return users.isEmpty() ? null : users.get(0);
    }
}