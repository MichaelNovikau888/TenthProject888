package com.bank.profile.service;

import com.bank.profile.dto.AccountDetailsDto;
import com.bank.profile.dto.ProfileDto;
import com.bank.profile.entity.AccountDetails;
import com.bank.profile.mapper.AccountDetailsMapper;
import com.bank.profile.repository.AccountDetailsRepository;
import com.bank.profile.service.impl.AccountDetailsServiceImpl;
import com.bank.profile.util.data.TestDataAccountDetails;
import com.bank.profile.util.data.TestDataProfile;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AccountDetailsServiceImplTest {
    @Mock
    private AccountDetailsRepository accountDetailsRepository;
    @Mock
    private AccountDetailsMapper accountDetailsMapper;
    @Mock
    private ProfileService profileService;
    @InjectMocks
    private AccountDetailsServiceImpl accountDetailsService;

    private AccountDetails accSaved1;
    private AccountDetails accSaved2;
    private AccountDetails accTransient;

    private AccountDetailsDto accDto1;
    private AccountDetailsDto accDto2;
    private AccountDetailsDto accDtoTransient;

    private ProfileDto newProfileDto;

    @BeforeEach
    public void setUp() {
        accSaved1 = TestDataAccountDetails.getSavedOne();
        accSaved2 = TestDataAccountDetails.getSavedTwo();
        accTransient = TestDataAccountDetails.getTransient();

        accDto1 = TestDataAccountDetails.getDto(accSaved1);
        accDto2 = TestDataAccountDetails.getDto(accSaved2);
        accDtoTransient = TestDataAccountDetails.getDto(accTransient);

        newProfileDto = TestDataProfile.getDto(TestDataProfile.getTransient());
    }

    @Test
    public void getOne_success() {
        when(accountDetailsMapper.toDto(accSaved1)).thenReturn(accDto1);
        when(accountDetailsRepository.findById(1L)).thenReturn(Optional.of(accSaved1));

        AccountDetailsDto result = accountDetailsService.get(1L);

        assertEquals(accDto1, result);
    }

    @Test
    public void getAll_success() {
        when(accountDetailsMapper.toDto(accSaved1)).thenReturn(accDto1);
        when(accountDetailsMapper.toDto(accSaved2)).thenReturn(accDto2);
        when(accountDetailsRepository.findAll()).thenReturn(Arrays.asList(accSaved1, accSaved2));

        List<AccountDetailsDto> result = accountDetailsService.getAll();

        assertEquals(2, result.size());
        assertTrue(result.contains(accDto1));
        assertTrue(result.contains(accDto2));
    }

    @Test
    public void create_success() {
        when(accountDetailsMapper.toEntity(accDtoTransient)).thenReturn(accTransient);
        when(accountDetailsRepository.save(accTransient)).thenReturn(accSaved1);
        when(accountDetailsMapper.toDto(accSaved1)).thenReturn(accDto1);
        when(profileService.createEmpty()).thenReturn(newProfileDto);

        AccountDetailsDto result = accountDetailsService.create(accDtoTransient);

        assertEquals(accDto1, result);
    }

    @Test
    public void update_success() {
        when(accountDetailsRepository.findById(1L)).thenReturn(Optional.of(accSaved1));
        when(accountDetailsMapper.toEntity(accDto1)).thenReturn(accSaved1);
        when(accountDetailsRepository.save(accSaved1)).thenReturn(accSaved1);
        when(accountDetailsMapper.toDto(accSaved1)).thenReturn(accDto1);

        AccountDetailsDto result = accountDetailsService.update(1L, accDto1);

        assertEquals(accDto1.getId(), result.getId());
        verify(accountDetailsRepository, times(1)).save(any(AccountDetails.class));
    }

    @Test
    public void delete_success() {
        when(accountDetailsRepository.findById(1L)).thenReturn(Optional.of(accSaved1));
        accountDetailsService.delete(1L);
        verify(accountDetailsRepository, times(1)).delete(any(AccountDetails.class));
    }
}
