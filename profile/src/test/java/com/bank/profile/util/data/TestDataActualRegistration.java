package com.bank.profile.util.data;

import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.entity.ActualRegistration;
import com.bank.profile.mapper.RegistrationMapper;
import org.mapstruct.factory.Mappers;

public class TestDataActualRegistration {
    public static ActualRegistration getSavedOne() {
        return ActualRegistration.builder()
                .id(1L)
                .country("Great Britain")
                .city("London")
                .index(123123L)
                .region("Region 1")
                .district("District 1")
                .locality("Locality 1")
                .street("Street 1")
                .houseNumber("house 1")
                .houseBlock("block 1")
                .flatNumber("flat 666")
                .build();
    }

    public static ActualRegistration getSavedTwo() {
        return ActualRegistration.builder()
                .id(2L)
                .country("Australia")
                .city("London")
                .index(432432L)
                .region("Region 22")
                .district("District 22")
                .locality("Locality 22")
                .street("Street 22")
                .houseNumber("house 22")
                .houseBlock("block 22")
                .flatNumber("flat 222")
                .build();
    }

    public static ActualRegistration getTransient() {
        return ActualRegistration.builder()
                .id(null)
                .country("Germany")
                .city("Bremen")
                .index(666999L)
                .region("Region 333")
                .district("District 333")
                .locality("Locality 333")
                .street("Street 333")
                .houseNumber("house 333")
                .houseBlock("block 333")
                .flatNumber("flat 333")
                .build();
    }

    public static RegistrationDto getDto(ActualRegistration entity) {
        RegistrationMapper mapper = Mappers.getMapper(RegistrationMapper.class);
        return mapper.toDto(entity);
    }
}
