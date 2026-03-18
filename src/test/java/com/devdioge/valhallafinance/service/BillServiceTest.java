package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.entity.CustomerEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.enums.PaymentMethod;
import com.devdioge.valhallafinance.exception.DuplicateElementException;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import jakarta.validation.constraints.Email;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class BillServiceTest {

    @Mock
    private BillRepository billRepository;

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private BillService billService;

    // Executa a conversão antes de cada teste
    @BeforeEach
    void setup() {
        var modelMapper = new ModelMapper();
        billService = new BillService(billRepository, customerRepository, modelMapper);
    }

    @Test
    @DisplayName("fatura criada com sucesso")
    void billCreatedSuccessfully() {
        // Arrange
        var customerEntity = new CustomerEntity();
        customerEntity.setId(1L);

        var dto = new BillDto(null, null, new BigDecimal("150.00"), null, null, null, customerEntity.getId());

        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusMonths(1);

        var entity = new BillEntity();
        entity.setId(1L);
        entity.setDueDate(dueDate);
        entity.setAmount(dto.getAmount());
        entity.setPaymentDate(null);
        entity.setStatus(BillingStatus.PENDING);
        entity.setPaymentMethod(null);
        entity.setCustomer(customerEntity);

        Mockito.when(customerRepository.findById(1L)).thenReturn(Optional.of(customerEntity));
        Mockito.when(billRepository.save(Mockito.any())).thenReturn(entity);

        // Act
        var result = billService.create(customerEntity.getId(), dto);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto.getAmount(), result.getAmount());
        Assertions.assertEquals(BillingStatus.PENDING, result.getStatus());
        Assertions.assertNull(result.getPaymentDate());
        Assertions.assertNull(result.getPaymentMethod());

        Mockito.verify(customerRepository).findById(customerEntity.getId());
        Mockito.verify(billRepository).save(Mockito.any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando Id do cliente não for encontrado")
    void shouldThrowExceptionWhenCustomerNotFound() {
        // Arrange
        Mockito.when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        var dto = new BillDto(null, null, new BigDecimal("150.00"), null, null, null, 1L);

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> billService.create(1L, dto));
    }

    @Test
    @DisplayName("Deve retornar lista de fatura quando cliente for encontrado")
    void shouldReturnBillsWhenCustomerExists() {
        // Arrange
        var customerEntity = new CustomerEntity();
        customerEntity.setId(1L);

        var billEntity = new BillEntity();
        billEntity.setId(1L);
        billEntity.setAmount(new BigDecimal("150.00"));

        Mockito.when(customerRepository.findById(customerEntity.getId())).thenReturn(Optional.of(customerEntity));
        Mockito.when(billRepository.findByCustomerId(customerEntity.getId())).thenReturn(List.of(billEntity));

        // Act
        var result = billService.findByCustomerId(customerEntity.getId());

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(billEntity.getId(), result.getFirst().getId());

        Mockito.verify(customerRepository).findById(customerEntity.getId());
        Mockito.verify(billRepository).findByCustomerId(customerEntity.getId());
    }

    @Test
    @DisplayName("Deve retornar lista de fatura quando metodo de pagamento for encontrado")
    void shouldReturnBillsWhenPaymentMethodExists() {
        // Arrange
        var entity = new BillEntity();
        entity.setPaymentMethod(PaymentMethod.CREDIT_CARD);

        Mockito.when(billRepository.findByPaymentMethod(entity.getPaymentMethod())).thenReturn(List.of(entity));

        // act
        var result = billService.findByPaymentMethod(entity.getPaymentMethod());

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(entity.getPaymentMethod(), result.getFirst().getPaymentMethod());

        Mockito.verify(billRepository).findByPaymentMethod(entity.getPaymentMethod());
    }

    @Test
    @DisplayName("Deve lançar exceção quando metodo de pagamento da fatura não for encontrado")
    void shouldThrowExceptionWhenPaymentMethodNotFound() {
        // Arrange
        Mockito.when(billRepository.findByPaymentMethod(PaymentMethod.PIX)).thenReturn(List.of());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> billService.findByPaymentMethod(PaymentMethod.PIX));
    }

    @Test
    @DisplayName("Deve retornar lista de fatura quando status for encontrado")
    void shouldReturnBillsWhenStatusExists() {
        // Arrange
        var entity = new BillEntity();
        entity.setStatus(BillingStatus.PAID);

        Mockito.when(billRepository.findByStatus(entity.getStatus())).thenReturn(List.of(entity));

        // act
        var result = billService.findByStatus(entity.getStatus());

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(entity.getStatus(), result.getFirst().getStatus());

        Mockito.verify(billRepository).findByStatus(entity.getStatus());
    }

    @Test
    @DisplayName("Deve lançar exceção quando status da fatura não for encontrado")
    void shouldThrowExceptionWhenStatusNotFound() {
        // Arrange
        Mockito.when(billRepository.findByStatus(BillingStatus.PAID)).thenReturn(List.of());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> billService.findByStatus(BillingStatus.PAID));
    }

    @Test
    @DisplayName("Deve retornar lista de fatura quando mês e ano forem encontrados")
    void shouldReturnBillsWhenMonthAndYearExists() {
        // Arrange
        Long year = 2026L;
        Long month = 6L;

        var billEntity = new BillEntity();
        billEntity.setId(1L);
        billEntity.setDueDate(LocalDate.of(year.intValue(), month.intValue(), 10));

        Mockito.when(billRepository.findByMonthAndYear(month, year)).thenReturn(List.of(billEntity));

        // Act
        var result = billService.findByMonthAndYear(month, year);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(month, result.getFirst().getDueDate().getMonthValue());
        Assertions.assertEquals(year, result.getFirst().getDueDate().getYear());

        Mockito.verify(billRepository).findByMonthAndYear(month, year);
    }

    @Test
    @DisplayName("Deve lançar exceção quando status da fatura não for encontrado")
    void shouldThrowExceptionWhenMonthAndYearNotFound() {
        // Arrange
        Long month = 6L;
        Long year = 2026L;

        Mockito.when(billRepository.findByMonthAndYear(month, year)).thenReturn(List.of());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> billService.findByMonthAndYear(month, year));
    }

    @Test
    @DisplayName("Atualizando fatura")
    void billUpdateSuccessfully() {
        // Arrange
        var dto = new BillDto(null, null, new BigDecimal("150.00"), null, null, null, 1L);

        var billEntity = new BillEntity();
        billEntity.setId(1L);

        Mockito.when(billRepository.findById(billEntity.getId())).thenReturn(Optional.of(billEntity));
        Mockito.when(billRepository.save(Mockito.any())).thenReturn(billEntity);

        // Act
        var result = billService.update(billEntity.getId(), dto);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto.getDueDate(), result.getDueDate());
        Assertions.assertEquals(dto.getAmount(), result.getAmount());
        Assertions.assertEquals(dto.getPaymentDate(), result.getPaymentDate());
        Assertions.assertEquals(dto.getStatus(), result.getStatus());
        Assertions.assertEquals(dto.getPaymentMethod(), result.getPaymentMethod());

        Mockito.verify(billRepository).findById(billEntity.getId());
        Mockito.verify(billRepository).save(Mockito.any());
    }

    @Test
    @DisplayName("Deve deletar fatura quando ID for encontrado")
    void shouldReturnIdWhenFoundToDelete() {
        // Arrange
        Mockito.when(billRepository.existsById(1L)).thenReturn(true);

        // Act
        billService.delete(1L);

        // Assert
        Mockito.verify(billRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Deve Lançar exceção quando ID da fatura não for encontrado")
    void shouldThrowAnExceptionWhenIdIsNotFoundToDelete() {
        // Arrange
        Mockito.when(billRepository.existsById(1L)).thenReturn(false);

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> billService.delete(1L));
    }
}