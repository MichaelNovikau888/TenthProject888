package com.bank.profile.service;

import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.entity.Registration;
import com.bank.profile.mapper.RegistrationMapper;
import com.bank.profile.repository.RegistrationRepository;
import com.bank.profile.service.impl.RegistrationServiceImpl;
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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RegistrationServiceImplTest {
    @Mock
    private RegistrationRepository registrationRepository;
    @Mock
    private RegistrationMapper registrationMapper;
    @InjectMocks
    private RegistrationServiceImpl registrationService;

    private Registration regSaved1;
    private Registration regSaved2;
    private Registration regTransient;

    private RegistrationDto regDto1;
    private RegistrationDto regDto2;
    private RegistrationDto regDtoTransient;

    @BeforeEach
    public void setUp() {

        regSaved1 = TestDataRegistration.getSavedOne();
        regSaved2 = TestDataRegistration.getSavedTwo();
        regTransient = TestDataRegistration.getTransient();

        regDto1 = TestDataRegistration.getDto(regSaved1);
        regDto2 = TestDataRegistration.getDto(regSaved2);
        regDtoTransient = TestDataRegistration.getDto(regTransient);
    }

    @Test
    public void getOne_success() {
        when(registrationMapper.toDto(regSaved1)).thenReturn(regDto1);
        when(registrationRepository.findById(1L)).thenReturn(Optional.of(regSaved1));

        RegistrationDto result = registrationService.get(1L);

        assertEquals(regDto1, result);
    }

    @Test
    public void getAll_success() {
        when(registrationMapper.toDto(regSaved1)).thenReturn(regDto1);
        when(registrationMapper.toDto(regSaved2)).thenReturn(regDto2);
        when(registrationRepository.findAll()).thenReturn(Arrays.asList(regSaved1, regSaved2));

        List<RegistrationDto> result = registrationService.getAll();

        int total = 2;
        assertEquals(total, result.size());

        assertNotNull(result.stream().filter(obj -> obj.equals(regDto1)));
        assertNotNull(result.stream().filter(obj -> obj.equals(regDto2)));
    }

    @Test
    public void create_success() {
        when(registrationMapper.toRegistration(regDtoTransient)).thenReturn(regTransient);
        when(registrationMapper.toDto(regSaved1)).thenReturn(regDto1);
        when(registrationRepository.save(regTransient)).thenReturn(regSaved1);

        RegistrationDto result = registrationService.create(regDtoTransient);

        assertEquals(regDto1, result);
    }

    @Test
    public void update_success() {
        when(registrationMapper.toDto(regSaved1)).thenReturn(regDto1);
        when(registrationMapper.toRegistration(regDto1)).thenReturn(regSaved1);
        when(registrationRepository.findById(1L)).thenReturn(Optional.of(regSaved1));
        when(registrationRepository.save(regSaved1)).thenReturn(regSaved1);

        RegistrationDto expect = regDto1;
        RegistrationDto result = registrationService.update(1L, expect);

        assertEquals(expect.getId(), result.getId());
        verify(registrationRepository, times(1)).save(any(Registration.class));
    }

    @Test
    public void delete_success() {
        when(registrationRepository.findById(1L)).thenReturn(Optional.of(regSaved1));
        registrationService.delete(1L);
        verify(registrationRepository, times(1)).delete(any(Registration.class));
    }
}
