package com.bank.profile.util.data;

import com.bank.profile.dto.AccountDetailsDto;
import com.bank.profile.entity.AccountDetails;
import com.bank.profile.mapper.AccountDetailsMapper;
import org.mapstruct.factory.Mappers;

public class TestDataAccountDetails {
    public static AccountDetails getSavedOne() {
        return AccountDetails.builder()
                .id(1L)
                .accountId(1L)
                .profile(TestDataProfile.getSavedOne())
                .build();
    }

    public static AccountDetails getSavedTwo() {
        return AccountDetails.builder()
                .id(2L)
                .accountId(2L)
                .profile(TestDataProfile.getSavedTwo())
                .build();
    }

    public static AccountDetails getTransient() {
        return AccountDetails.builder()
                .id(null)
                .accountId(3L)
                .profile(TestDataProfile.getTransient())
                .build();
    }

    public static AccountDetailsDto getDto(AccountDetails entity) {
        AccountDetailsMapper mapper = Mappers.getMapper(AccountDetailsMapper.class);
        return mapper.toDto(entity);
    }
}
