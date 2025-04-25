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

    private final AccountDetails accSaved1 = TestDataAccountDetails.getSavedOne();
    private final AccountDetails accSaved2 = TestDataAccountDetails.getSavedTwo();
    private final AccountDetails accNew = TestDataAccountDetails.getNew();

    private final AccountDetailsDto accDto1 = TestDataAccountDetails.getDto(accSaved1);
    private final AccountDetailsDto accDto2 = TestDataAccountDetails.getDto(accSaved2);
    private final AccountDetailsDto accDtoNew = TestDataAccountDetails.getDto(accNew);

    private final ProfileDto profileDtoNew = TestDataProfile.getDto(TestDataProfile.getNew());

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
        when(accountDetailsMapper.toEntity(accDtoNew)).thenReturn(accNew);
        when(accountDetailsRepository.save(accNew)).thenReturn(accSaved1);
        when(accountDetailsMapper.toDto(accSaved1)).thenReturn(accDto1);
        when(profileService.createEmpty()).thenReturn(profileDtoNew);

        AccountDetailsDto result = accountDetailsService.create(accDtoNew);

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
