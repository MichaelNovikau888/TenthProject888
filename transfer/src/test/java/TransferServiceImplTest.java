import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.entity.AccountTransfer;
import com.bank.transfer.entity.CardTransfer;
import com.bank.transfer.entity.PhoneTransfer;
import com.bank.transfer.exception.GlobalExceptionHandler;
import com.bank.transfer.kafka.TransferProducer;
import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.repository.AccountTransferRepository;
import com.bank.transfer.repository.CardTransferRepository;
import com.bank.transfer.repository.PhoneTransferRepository;
import com.bank.transfer.service.TransferServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;



import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;

@ExtendWith(MockitoExtension.class)
class TransferServiceImplTest {

    @Mock
    private AccountTransferRepository accountTransferRepository;

    @Mock
    private CardTransferRepository cardTransferRepository;

    @Mock
    private PhoneTransferRepository phoneTransferRepository;

    @Mock
    private AccountTransferMapper accountTransferMapper;

    @Mock
    private CardTransferMapper cardTransferMapper;

    @Mock
    private PhoneTransferMapper phoneTransferMapper;

    @Mock
    private TransferProducer transferProducer;

    @Mock
    private GlobalExceptionHandler exceptionHandler;

    @InjectMocks
    private TransferServiceImpl transferService;

    private AccountTransferDto accountTransferDto;
    private AccountTransfer accountTransfer;
    private CardTransferDto cardTransferDto;
    private CardTransfer cardTransfer;
    private PhoneTransferDto phoneTransferDto;
    private PhoneTransfer phoneTransfer;

    @BeforeEach
    void setUp() {
        accountTransferDto = createAccountTransferDto();
        accountTransfer = createAccountTransfer();
        cardTransferDto = createCardTransferDto();
        cardTransfer = createCardTransfer();
        phoneTransferDto = createPhoneTransferDto();
        phoneTransfer = createPhoneTransfer();
    }

    private AccountTransferDto createAccountTransferDto() {
        AccountTransferDto dto = new AccountTransferDto();
        dto.setAccountNumber(TestConstants.ACCOUNT_NUMBER);
        dto.setAmount(TestConstants.AMOUNT);
        dto.setAccountDetailsId(TestConstants.ACCOUNT_DETAILS_ID);
        return dto;
    }

    private AccountTransfer createAccountTransfer() {
        AccountTransfer entity = new AccountTransfer();
        entity.setId(TestConstants.ID);
        entity.setAccountNumber(TestConstants.ACCOUNT_NUMBER);
        entity.setAmount(TestConstants.AMOUNT);
        entity.setAccountDetailsId(TestConstants.ACCOUNT_DETAILS_ID);
        return entity;
    }

    private CardTransferDto createCardTransferDto() {
        CardTransferDto dto = new CardTransferDto();
        dto.setCardNumber(TestConstants.CARD_NUMBER);
        dto.setAmount(TestConstants.AMOUNT);
        dto.setAccountDetailsId(TestConstants.ACCOUNT_DETAILS_ID);
        return dto;
    }

    private CardTransfer createCardTransfer() {
        CardTransfer entity = new CardTransfer();
        entity.setId(TestConstants.ID);
        entity.setCardNumber(TestConstants.CARD_NUMBER);
        entity.setAmount(TestConstants.AMOUNT);
        entity.setAccountDetailsId(TestConstants.ACCOUNT_DETAILS_ID);
        return entity;
    }

    private PhoneTransferDto createPhoneTransferDto() {
        PhoneTransferDto dto = new PhoneTransferDto();
        dto.setPhoneNumber(TestConstants.PHONE_NUMBER);
        dto.setAmount(TestConstants.AMOUNT);
        dto.setAccountDetailsId(TestConstants.ACCOUNT_DETAILS_ID);
        return dto;
    }

    private PhoneTransfer createPhoneTransfer() {
        PhoneTransfer entity = new PhoneTransfer();
        entity.setId(TestConstants.ID);
        entity.setPhoneNumber(TestConstants.PHONE_NUMBER);
        entity.setAmount(TestConstants.AMOUNT);
        entity.setAccountDetailsId(TestConstants.ACCOUNT_DETAILS_ID);
        return entity;
    }

    // Tests for saveAccountTransfer
    @Test
    void saveAccountTransfer_success() {
        when(accountTransferMapper.toEntity(accountTransferDto)).thenReturn(accountTransfer);
        when(accountTransferRepository.save(accountTransfer)).thenReturn(accountTransfer);
        when(accountTransferMapper.toDto(accountTransfer)).thenReturn(accountTransferDto);

        transferService.saveAccountTransfer(accountTransferDto);

        verify(accountTransferMapper).toEntity(accountTransferDto);
        verify(accountTransferRepository).save(accountTransfer);
        verify(accountTransferMapper).toDto(accountTransfer);
        verify(transferProducer).sendAccountTransferToSuspicious(accountTransferDto);
        verifyNoInteractions(exceptionHandler);
        verifyNoMoreInteractions(exceptionHandler);
    }

    @Test
    void saveAccountTransfer_negativeAmount_throwsException() {
        accountTransferDto.setAmount(TestConstants.AMOUNT.negate());
        when(accountTransferMapper.toEntity(accountTransferDto)).thenReturn(accountTransfer);
        when(accountTransferRepository.save(accountTransfer)).thenThrow(new RuntimeException("Negative amount"));

        assertThrows(RuntimeException.class, () -> transferService.saveAccountTransfer(accountTransferDto));

        verify(accountTransferMapper).toEntity(accountTransferDto);
        verify(accountTransferRepository).save(accountTransfer);
        verify(exceptionHandler).handleException(any(Exception.class), eq(null));
        verifyNoInteractions(transferProducer);
        verifyNoMoreInteractions(transferProducer);
    }

    @Test
    void saveAccountTransfer_nullDto_throwsException() {
        assertThrows(RuntimeException.class, () -> transferService.saveAccountTransfer(null));

        verify(exceptionHandler).handleException(any(IllegalArgumentException.class), eq(null));
        verifyNoInteractions(accountTransferMapper, accountTransferRepository, transferProducer);
    }

    // Tests for saveCardTransfer
    @Test
    void saveCardTransfer_success() {
        when(cardTransferMapper.toEntity(cardTransferDto)).thenReturn(cardTransfer);
        when(cardTransferRepository.save(cardTransfer)).thenReturn(cardTransfer);
        when(cardTransferMapper.toDto(cardTransfer)).thenReturn(cardTransferDto);

        transferService.saveCardTransfer(cardTransferDto);

        verify(cardTransferMapper).toEntity(cardTransferDto);
        verify(cardTransferRepository).save(cardTransfer);
        verify(cardTransferMapper).toDto(cardTransfer);
        verify(transferProducer).sendCardTransferToSuspicious(cardTransferDto);
        verifyNoInteractions(exceptionHandler);
        verifyNoMoreInteractions(exceptionHandler);
    }

    @Test
    void saveCardTransfer_negativeAmount_throwsException() {
        cardTransferDto.setAmount(TestConstants.AMOUNT.negate());
        when(cardTransferMapper.toEntity(cardTransferDto)).thenReturn(cardTransfer);
        when(cardTransferRepository.save(cardTransfer)).thenThrow(new RuntimeException("Negative amount"));

        assertThrows(RuntimeException.class, () -> transferService.saveCardTransfer(cardTransferDto));

        verify(cardTransferMapper).toEntity(cardTransferDto);
        verify(cardTransferRepository).save(cardTransfer);
        verify(exceptionHandler).handleException(any(Exception.class), eq(null));
        verifyNoInteractions(transferProducer);
        verifyNoMoreInteractions(transferProducer);
    }

    @Test
    void saveCardTransfer_nullDto_throwsException() {
        assertThrows(RuntimeException.class, () -> transferService.saveCardTransfer(null));

        verify(exceptionHandler).handleException(any(IllegalArgumentException.class), eq(null));
        verifyNoInteractions(cardTransferMapper, cardTransferRepository, transferProducer);
        verifyNoMoreInteractions(cardTransferMapper, cardTransferRepository, transferProducer);
    }

    // Tests for savePhoneTransfer
    @Test
    void savePhoneTransfer_success() {
        when(phoneTransferMapper.toEntity(phoneTransferDto)).thenReturn(phoneTransfer);
        when(phoneTransferRepository.save(phoneTransfer)).thenReturn(phoneTransfer);
        when(phoneTransferMapper.toDto(phoneTransfer)).thenReturn(phoneTransferDto);

        transferService.savePhoneTransfer(phoneTransferDto);

        verify(phoneTransferMapper).toEntity(phoneTransferDto);
        verify(phoneTransferRepository).save(phoneTransfer);
        verify(phoneTransferMapper).toDto(phoneTransfer);
        verify(transferProducer).sendPhoneTransferToSuspicious(phoneTransferDto);
        verifyNoInteractions(exceptionHandler);
        verifyNoMoreInteractions(exceptionHandler);
    }

    @Test
    void savePhoneTransfer_negativeAmount_throwsException() {
        phoneTransferDto.setAmount(TestConstants.AMOUNT.negate());
        when(phoneTransferMapper.toEntity(phoneTransferDto)).thenReturn(phoneTransfer);
        when(phoneTransferRepository.save(phoneTransfer)).thenThrow(new RuntimeException("Negative amount"));

        assertThrows(RuntimeException.class, () -> transferService.savePhoneTransfer(phoneTransferDto));

        verify(phoneTransferMapper).toEntity(phoneTransferDto);
        verify(phoneTransferRepository).save(phoneTransfer);
        verify(exceptionHandler).handleException(any(Exception.class), eq(null));
        verifyNoInteractions(transferProducer);
        verifyNoMoreInteractions(transferProducer);
    }

    @Test
    void savePhoneTransfer_nullDto_throwsException() {
        assertThrows(RuntimeException.class, () -> transferService.savePhoneTransfer(null));

        verify(exceptionHandler).handleException(any(IllegalArgumentException.class), eq(null));
        verifyNoInteractions(phoneTransferMapper, phoneTransferRepository, transferProducer);
        verifyNoMoreInteractions(phoneTransferMapper, phoneTransferRepository, transferProducer);
    }
}