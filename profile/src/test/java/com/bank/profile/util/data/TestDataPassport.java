package com.bank.profile.util.data;

import com.bank.profile.dto.PassportDto;
import com.bank.profile.entity.Passport;
import com.bank.profile.mapper.PassportMapper;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;

public class TestDataPassport {
    public static Passport getSavedOne() {
        return Passport.builder()
                .id(1L)
                .series(1234)
                .number(567890L)
                .lastName("Doe")
                .firstName("John")
                .middleName("Edward")
                .gender("M")
                .birthDate(LocalDate.of(1990, 1, 15))
                .birthPlace("New York, USA")
                .issuedBy("NY Department of State")
                .dateOfIssue(LocalDate.of(2010, 5, 20))
                .divisionCode(770001)
                .expirationDate(LocalDate.of(2030, 5, 20))
                .registration(TestDataRegistration.getSavedOne())
                .build();
    }

    public static Passport getSavedTwo() {
        return Passport.builder()
                .id(2L)
                .series(1234)
                .number(567890L)
                .lastName("Doe")
                .firstName("John")
                .middleName("Edward")
                .gender("M")
                .birthDate(LocalDate.of(1990, 1, 15))
                .birthPlace("New York, USA")
                .issuedBy("NY Department of State")
                .dateOfIssue(LocalDate.of(2010, 5, 20))
                .divisionCode(770001)
                .expirationDate(LocalDate.of(2030, 5, 20))
                .registration(TestDataRegistration.getSavedOne())
                .build();
    }

    public static Passport getTransient() {
        return Passport.builder()
                .id(null)
                .series(1234)
                .number(567890L)
                .lastName("Doe")
                .firstName("John")
                .middleName("Edward")
                .gender("M")
                .birthDate(LocalDate.of(1990, 1, 15))
                .birthPlace("New York, USA")
                .issuedBy("NY Department of State")
                .dateOfIssue(LocalDate.of(2010, 5, 20))
                .divisionCode(770001)
                .expirationDate(LocalDate.of(2030, 5, 20))
                .registration(TestDataRegistration.getSavedOne())
                .build();
    }

    public static PassportDto getDto(Passport entity) {
        PassportMapper mapper = Mappers.getMapper(PassportMapper.class);
        return mapper.toDto(entity);
    }
}
