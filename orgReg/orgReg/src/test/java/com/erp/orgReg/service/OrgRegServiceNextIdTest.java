package com.erp.orgReg.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.erp.orgReg.repository.OrgRegRepository;
import com.erp.orgReg.repository.RoleRepository;
import com.erp.orgReg.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class OrgRegServiceNextIdTest {

    @Mock
    private OrgRegRepository orgRegRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private OrgRegService orgRegService;

    @Test
    void shouldReturnNextOrganizationIdBasedOnLatestRecord() {
        when(orgRegRepository.findMaxOrgId()).thenReturn(5L);

        Long nextId = orgRegService.getNextOrganizationId();

        assertEquals(6L, nextId);
    }
}
