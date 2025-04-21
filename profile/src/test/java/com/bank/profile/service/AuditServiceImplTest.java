package com.bank.profile.service;

import com.bank.profile.dto.AuditDto;
import com.bank.profile.entity.Audit;
import com.bank.profile.kafka.producer.AuditProducer;
import com.bank.profile.mapper.AuditMapper;
import com.bank.profile.repository.AuditRepository;
import com.bank.profile.service.impl.AuditServiceImpl;
import com.bank.profile.util.data.TestDataAudit;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuditServiceImplTest {
    @Mock
    private AuditRepository auditRepository;
    @Mock
    private AuditProducer auditProducer;
    @Mock
    private AuditMapper auditMapper;
    @Mock
    private ObjectMapper objMapper;
    @Mock
    private ObjectWriter objWriter;

    private AuditServiceImpl auditService;

    private Object payload;
    private String jsonNew = "{\"id\":1,}";

    private Audit audit;
    private AuditDto auditCreatedDto;

    @BeforeEach
    public void setUp() {
        when(objMapper.writer()).thenReturn(objWriter);
        auditService = new AuditServiceImpl(auditRepository, auditProducer, auditMapper, objMapper);

        payload = TestDataAudit.NewPayload();
        audit = TestDataAudit.getNewAudit();
        auditCreatedDto = TestDataAudit.getDto(audit);
    }

    @Test
    public void create_success() throws JsonProcessingException {
        when(auditRepository.save(any(Audit.class))).thenReturn(audit);
        when(auditMapper.toDto(audit)).thenReturn(auditCreatedDto);

        when(objWriter.writeValueAsString(payload)).thenReturn(jsonNew);

        auditService.create(payload);

        assertNull(audit.getModifiedBy());
        assertNull(audit.getModifiedAt());

        verify(objWriter, times(1)).writeValueAsString(payload);
        verify(auditRepository, times(1)).save(any(Audit.class));
        verify(auditProducer, times(1)).sendAudit(auditCreatedDto);
    }

    @Test
    public void update_success_payload() throws JsonProcessingException {
        when(auditRepository.save(any(Audit.class))).thenReturn(audit);
        when(auditRepository.findByEntityTypeAndEntityJsonContains(any(String.class), any(String.class)))
                .thenReturn(Optional.of(audit));
        when(auditMapper.toDto(audit)).thenReturn(auditCreatedDto);

        when(objWriter.writeValueAsString(payload)).thenReturn(jsonNew);

        auditService.update(payload);

        assertNotNull(audit.getModifiedBy());
        assertNotNull(audit.getModifiedAt());

        verify(objWriter, times(1)).writeValueAsString(payload);
        verify(auditRepository, times(1)).save(any(Audit.class));
        verify(auditProducer, times(1)).sendAudit(auditCreatedDto);
    }

    @Test
    public void update_success_empty() throws JsonProcessingException {
        when(auditRepository.findByEntityTypeAndEntityJsonContains(any(String.class), any(String.class)))
                .thenReturn(Optional.empty());

        when(objWriter.writeValueAsString(payload)).thenReturn(jsonNew);

        auditService.update(payload);

        verify(auditRepository, times(0)).save(any(Audit.class));
        verify(auditProducer, times(0)).sendAudit(auditCreatedDto);
    }
}
