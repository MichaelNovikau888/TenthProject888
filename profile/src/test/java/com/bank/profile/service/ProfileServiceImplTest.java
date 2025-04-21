package com.bank.profile.service;


import com.bank.profile.dto.PassportDto;
import com.bank.profile.dto.ProfileDto;
import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.entity.Profile;
import com.bank.profile.exception.EntityNotUniqueException;
import com.bank.profile.mapper.ProfileMapper;
import com.bank.profile.repository.ProfileRepository;
import com.bank.profile.service.impl.ProfileServiceImpl;
import com.bank.profile.util.data.TestDataPassport;
import com.bank.profile.util.data.TestDataProfile;
import com.bank.profile.util.data.TestDataRegistration;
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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProfileServiceImplTest {
    @Mock
    private ProfileRepository profileRepository;
    @Mock
    private ProfileMapper profileMapper;
    @InjectMocks
    private ProfileServiceImpl profileService;

    @Mock
    private RegistrationService registrationService;
    @Mock
    private PassportService passportService;

    private Profile profileSaved1;
    private Profile profileSaved2;
    private Profile profileTransient;

    private ProfileDto dto1;
    private ProfileDto dto2;
    private ProfileDto dtoTransient;

    @BeforeEach
    public void setUp() {
        profileSaved1 = TestDataProfile.getSavedOne();
        profileSaved2 = TestDataProfile.getSavedTwo();

        profileTransient = TestDataProfile.getTransient();

        dto1 = TestDataProfile.getDto(profileSaved1);
        dto2 = TestDataProfile.getDto(profileSaved2);
        dtoTransient = TestDataProfile.getDto(profileTransient);
    }

    @Test
    public void getOne_success() {
        when(profileMapper.toDto(profileSaved1)).thenReturn(dto1);
        when(profileRepository.findById(1L)).thenReturn(Optional.of(profileSaved1));

        ProfileDto result = profileService.get(1L);

        assertEquals(dto1, result);
    }

    @Test
    public void getAll_success() {
        when(profileMapper.toDto(profileSaved1)).thenReturn(dto1);
        when(profileMapper.toDto(profileSaved2)).thenReturn(dto2);
        when(profileRepository.findAll()).thenReturn(Arrays.asList(profileSaved1, profileSaved2));

        List<ProfileDto> result = profileService.getAll();

        assertEquals(2, result.size());
        assertTrue(result.contains(dto1));
        assertTrue(result.contains(dto2));
    }

    @Test
    public void createEmpty_success() {

        RegistrationDto newRegistrationDto = TestDataRegistration.getDto(TestDataRegistration.getSavedOne());
        PassportDto newPassportDto = TestDataPassport.getDto(TestDataPassport.getSavedOne());
        when(registrationService.create(any(RegistrationDto.class))).thenReturn(newRegistrationDto);
        when(passportService.create(any(PassportDto.class))).thenReturn(newPassportDto);

        when(profileMapper.toEntity(any(ProfileDto.class))).thenReturn(profileTransient);
        when(profileRepository.save(any(Profile.class))).thenReturn(profileSaved1);
        when(profileMapper.toDto(profileSaved1)).thenReturn(dto1);

        ProfileDto result = profileService.createEmpty();

        assertEquals(dto1, result);
        verify(profileRepository, times(1)).save(any(Profile.class));
    }

    @Test
    public void create_success() {
        when(profileMapper.toEntity(any(ProfileDto.class))).thenReturn(profileTransient);
        when(profileRepository.save(profileTransient)).thenReturn(profileSaved1);
        when(profileMapper.toDto(profileSaved1)).thenReturn(dto1);

        ProfileDto result = profileService.create(dtoTransient);

        assertEquals(dto1, result);
    }

    @Test
    public void create_fail_uniqueSnils() {
        when(profileRepository.findBySnils(anyLong())).thenReturn(Optional.of(profileSaved1));

        assertThrows(EntityNotUniqueException.class, () -> profileService.create(dtoTransient));
    }

    @Test
    public void create_fail_uniqueInn() {
        when(profileRepository.findBySnils(anyLong())).thenReturn(Optional.empty());
        when(profileRepository.findByInn(anyLong())).thenReturn(Optional.of(profileSaved1));

        assertThrows(EntityNotUniqueException.class, () -> profileService.create(dtoTransient));
    }

    @Test
    public void update_success() {
        when(profileRepository.findById(1L)).thenReturn(Optional.of(profileSaved1));
        when(profileMapper.toEntity(dto1)).thenReturn(profileSaved1);
        when(profileRepository.save(profileSaved1)).thenReturn(profileSaved1);
        when(profileMapper.toDto(profileSaved1)).thenReturn(dto1);

        ProfileDto result = profileService.update(1L, dto1);

        assertEquals(dto1.getId(), result.getId());
        verify(profileRepository, times(1)).save(any(Profile.class));
    }

    @Test
    public void delete_success() {
        when(profileRepository.findById(1L)).thenReturn(Optional.of(profileSaved1));
        profileService.delete(1L);
        verify(profileRepository, times(1)).delete(any(Profile.class));
    }
}
