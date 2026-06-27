package com.erp.orgReg.repository;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.erp.orgReg.entity.RoleEntity;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, BigDecimal> {

    Optional<RoleEntity> findByRoleName(String roleName);

}