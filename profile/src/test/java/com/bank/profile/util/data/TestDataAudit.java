package com.bank.profile.util.data;

import com.bank.profile.dto.AuditDto;
import com.bank.profile.entity.Audit;
import com.bank.profile.mapper.AuditMapper;
import com.bank.profile.util.audit.EntityType;
import com.bank.profile.util.audit.OperationType;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;

public class TestDataAudit {

    public static Object NewPayload() {
        return TestDataRegistration.getDto(
                TestDataRegistration.getSavedOne());
    }

    public static Audit getNewAudit() {
        return Audit.builder()
                .id(1L)
                .entityType(EntityType.RegistrationDto.toString())
                .operationType(OperationType.Create.toString())
                .createdBy("user")
                .createdAt(LocalDateTime.now())
                .entityJson("{id: 1}")
                .build();
    }

    public static AuditDto getDto(Audit entity) {
        AuditMapper mapper = Mappers.getMapper(AuditMapper.class);
        return mapper.toDto(entity);
    }
}
