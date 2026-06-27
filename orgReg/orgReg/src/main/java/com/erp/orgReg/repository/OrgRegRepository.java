package com.erp.orgReg.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.erp.orgReg.entity.OrgRegEntity;

@Repository
public interface OrgRegRepository extends JpaRepository<OrgRegEntity, Long> {

    boolean existsByRegistrationNo(String registrationNo);

    Optional<OrgRegEntity> findTopByOrderByOrgIdDesc();

    @Query("SELECT COALESCE(MAX(o.orgId), 0) FROM OrgRegEntity o")
    Long findMaxOrgId();

}