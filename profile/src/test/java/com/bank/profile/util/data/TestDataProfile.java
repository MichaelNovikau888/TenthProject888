package com.bank.profile.util.data;

import com.bank.profile.dto.ProfileDto;
import com.bank.profile.entity.Profile;
import com.bank.profile.mapper.ProfileMapper;
import org.mapstruct.factory.Mappers;

public class TestDataProfile {
    public static Profile getSavedOne() {
        return Profile.builder()
                .id(1L)
                .phoneNumber(79001234567L)
                .email("john.doe@example.com")
                .nameOnCard("JOHN DOE")
                .inn(123456L)
                .snils(11223344L)
                .actualRegistration(TestDataActualRegistration.getSavedOne())
                .passport(TestDataPassport.getSavedOne())
                .build();
    }

    public static Profile getSavedTwo() {
        return Profile.builder()
                .id(2L)
                .phoneNumber(79001234567L)
                .email("john.doe@example.com")
                .nameOnCard("JOHN DOE")
                .inn(654321L)
                .snils(44332211L)
                .actualRegistration(TestDataActualRegistration.getSavedOne())
                .passport(TestDataPassport.getSavedOne())
                .build();
    }

    public static Profile getTransient() {
        return Profile.builder()
                .id(null)
                .phoneNumber(79001234567L)
                .email("john.doe@example.com")
                .nameOnCard("JOHN DOE")
                .inn(123456L)
                .snils(11223344L)
                .actualRegistration(TestDataActualRegistration.getSavedOne())
                .passport(TestDataPassport.getSavedOne())
                .build();
    }

    public static ProfileDto getDto(Profile entity) {
        ProfileMapper mapper = Mappers.getMapper(ProfileMapper.class);
        return mapper.toDto(entity);
    }
}
