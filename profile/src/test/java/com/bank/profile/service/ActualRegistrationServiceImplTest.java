package com.bank.profile.service;

import com.bank.profile.dto.RegistrationDto;
import com.bank.profile.entity.ActualRegistration;
import com.bank.profile.mapper.RegistrationMapper;
import com.bank.profile.repository.ActualRegistrationRepository;
import com.bank.profile.service.impl.ActualRegistrationServiceImpl;
import com.bank.profile.util.data.TestDataActualRegistration;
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
public class ActualRegistrationServiceImplTest {
    @Mock
    private ActualRegistrationRepository registrationRepository;
    @Mock
    private RegistrationMapper registrationMapper;
    @InjectMocks
    private ActualRegistrationServiceImpl registrationService;

    private ActualRegistration regSaved1;
    private ActualRegistration regSaved2;
    private ActualRegistration regTransient;

    private RegistrationDto regDto1;
    private RegistrationDto regDto2;
    private RegistrationDto regDtoTransient;

    @BeforeEach
    public void setUp() {

        regSaved1 = TestDataActualRegistration.getSavedOne();
        regSaved2 = TestDataActualRegistration.getSavedTwo();
        regTransient = TestDataActualRegistration.getTransient();

        regDto1 = TestDataActualRegistration.getDto(regSaved1);
        regDto2 = TestDataActualRegistration.getDto(regSaved2);
        regDtoTransient = TestDataActualRegistration.getDto(regTransient);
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
        when(registrationMapper.toActualRegistration(regDtoTransient)).thenReturn(regTransient);
        when(registrationMapper.toDto(regSaved1)).thenReturn(regDto1);
        when(registrationRepository.save(regTransient)).thenReturn(regSaved1);

        RegistrationDto result = registrationService.create(regDtoTransient);

        assertEquals(regDto1, result);
    }

    @Test
    public void update_success() {
        when(registrationMapper.toDto(regSaved1)).thenReturn(regDto1);
        when(registrationMapper.toActualRegistration(regDto1)).thenReturn(regSaved1);
        when(registrationRepository.findById(1L)).thenReturn(Optional.of(regSaved1));
        when(registrationRepository.save(regSaved1)).thenReturn(regSaved1);

        RegistrationDto expect = regDto1;
        RegistrationDto result = registrationService.update(1L, expect);

        assertEquals(expect.getId(), result.getId());
        verify(registrationRepository, times(1)).save(any(ActualRegistration.class));
    }

    @Test
    public void delete_success() {
        when(registrationRepository.findById(1L)).thenReturn(Optional.of(regSaved1));
        registrationService.delete(1L);
        verify(registrationRepository, times(1)).delete(any(ActualRegistration.class));
    }
}
