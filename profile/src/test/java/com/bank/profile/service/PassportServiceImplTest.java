package com.bank.profile.service;

import com.bank.profile.dto.PassportDto;
import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.entity.Passport;
import com.bank.profile.mapper.PassportMapper;
import com.bank.profile.repository.PassportRepository;
import com.bank.profile.repository.RegistrationRepository;
import com.bank.profile.service.impl.PassportServiceImpl;
import com.bank.profile.util.data.TestDataPassport;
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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PassportServiceImplTest {
    @Mock
    private PassportRepository passportRepository;
    @Mock
    private PassportMapper passportMapper;
    @Mock
    private RegistrationRepository registrationRepository;

    @InjectMocks
    private PassportServiceImpl passportService;

    private Passport passportSaved1;
    private Passport passportSaved2;
    private Passport passportTransient;

    private PassportDto passportDto1;
    private PassportDto passportDto2;
    private PassportDto passportDtoTransient;

    @BeforeEach
    public void setUp() {
        passportSaved1 = TestDataPassport.getSavedOne();
        passportSaved2 = TestDataPassport.getSavedTwo();
        passportTransient = TestDataPassport.getTransient();

        passportDto1 = TestDataPassport.getDto(passportSaved1);
        passportDto2 = TestDataPassport.getDto(passportSaved2);
        passportDtoTransient = TestDataPassport.getDto(passportTransient);
    }

    @Test
    public void GetOne_Success() {
        when(passportMapper.toDto(passportSaved1)).thenReturn(passportDto1);
        when(passportRepository.findById(1L)).thenReturn(Optional.of(passportSaved1));

        PassportDto result = passportService.get(1L);

        assertEquals(passportDto1, result);
    }

    @Test
    public void GetAll_Success() {
        when(passportMapper.toDto(passportSaved1)).thenReturn(passportDto1);
        when(passportMapper.toDto(passportSaved2)).thenReturn(passportDto2);
        when(passportRepository.findAll()).thenReturn(Arrays.asList(passportSaved1, passportSaved2));

        List<PassportDto> result = passportService.getAll();

        assertEquals(2, result.size());
        assertNotNull(result.stream().filter(obj -> obj.equals(passportDto1)));
        assertNotNull(result.stream().filter(obj -> obj.equals(passportDto2)));
    }

    @Test
    public void Create_Success() {
        when(passportMapper.toEntity(passportDtoTransient)).thenReturn(passportTransient);
        when(passportMapper.toDto(passportSaved1)).thenReturn(passportDto1);
        when(passportRepository.save(passportTransient)).thenReturn(passportSaved1);
        when(registrationRepository.findById(passportTransient.getRegistration().getId()))
                .thenReturn(Optional.of(passportSaved1.getRegistration()));

        PassportDto result = passportService.create(passportDtoTransient);

        assertEquals(passportDto1, result);
    }

    @Test
    public void Update_Success() {
        when(passportMapper.toDto(passportSaved1)).thenReturn(passportDto1);
        when(passportMapper.toEntity(passportDto1)).thenReturn(passportSaved1);
        when(passportRepository.findById(1L)).thenReturn(Optional.of(passportSaved1));
        when(passportRepository.save(passportSaved1)).thenReturn(passportSaved1);
        when(registrationRepository.findById(passportSaved1.getRegistration().getId()))
                .thenReturn(Optional.of(passportSaved1.getRegistration()));

        PassportDto result = passportService.update(1L, passportDto1);

        assertEquals(passportDto1.getId(), result.getId());
        verify(passportRepository, times(1)).save(any(Passport.class));
    }

    @Test
    public void Delete_Success() {
        when(passportRepository.findById(1L)).thenReturn(Optional.of(passportSaved1));
        passportService.delete(1L);
        verify(passportRepository, times(1)).delete(any(Passport.class));
    }
}
