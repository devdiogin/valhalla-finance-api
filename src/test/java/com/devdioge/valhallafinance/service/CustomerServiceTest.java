package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.customer.CustomerRequestDto;
import com.devdioge.valhallafinance.exception.DuplicateElementException;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.model.CustomerEntity;
import com.devdioge.valhallafinance.repository.CustomerRepository;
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

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    // Executa a conversão antes de cada teste
    @BeforeEach
    void setup() {
        var modelMapper = new ModelMapper();
        customerService = new CustomerService(customerRepository, modelMapper);
    }

    @Test
    @DisplayName("Cliente criado com sucesso")
    void clientCreatedSuccessfully() {
        // Arrange
        var dto = new CustomerRequestDto("Diogenes", "Diogenes",
                "12345678925", "34999999999", "email@test.com", true);

        var entity = new CustomerEntity();
        entity.setId(1L);
        entity.setName(dto.getName());
        entity.setLegalRepresentativeDocument(dto.getLegalRepresentativeDocument());

        Mockito.when(customerRepository.existsByName(dto.getName())).thenReturn(false);
        Mockito.when(customerRepository.existsByLegalRepresentativeDocument(dto.getLegalRepresentativeDocument())).thenReturn(false);
        Mockito.when(customerRepository.save(Mockito.any())).thenReturn(entity);

        // Act
        var result = customerService.create(dto);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto.getName(), result.getName());
        Assertions.assertEquals(dto.getLegalRepresentative(), result.getLegalRepresentative());
        Assertions.assertEquals(dto.getLegalRepresentativeDocument(), result.getLegalRepresentativeDocument());
        Assertions.assertEquals(dto.getLegalRepresentativeDocument(), result.getLegalRepresentativeDocument());
        Assertions.assertEquals(dto.getPhone(), result.getPhone());
        Assertions.assertEquals(dto.getEmail(), result.getEmail());

    }

    @Test
    @DisplayName("Deve lançar exceção quando nome do cliente já existir")
    void throwExceptionWhenNameAlreadyExists() {
        // Arrange
        var dto = new CustomerRequestDto("Diogenes", "Diogenes",
                "12345678925", "34999999999", "email@test.com", true);

        var entity = new CustomerEntity();
        entity.setId(1L);
        entity.setName(dto.getName());

        Mockito.when(customerRepository.existsByName(dto.getName())).thenReturn(true);

        // Act + Assert
        Assertions.assertThrows(DuplicateElementException.class, () -> customerService.create(dto));
    }

    @Test
    @DisplayName("Deve lançar exceção quando documento do cliente já existir")
    void throwExceptionWhenDocumentAlreadyExists() {
        // Arrange
        var dto = new CustomerRequestDto("Diogenes", "Diogenes",
                "12345678925", "34999999999", "email@test.com", true);

        var entity = new CustomerEntity();
        entity.setId(1L);
        entity.setName(dto.getName());
        entity.setLegalRepresentativeDocument(dto.getLegalRepresentativeDocument());

        Mockito.when(customerRepository.existsByName(dto.getName())).thenReturn(false);
        Mockito.when(customerRepository.existsByLegalRepresentativeDocument(dto.getLegalRepresentativeDocument())).thenReturn(true);

        // Act + Assert
        Assertions.assertThrows(DuplicateElementException.class, () -> customerService.create(dto));
    }

    @Test
    @DisplayName("Deve retornar cliente quando ID for encontrado")
    void shouldReturnIdWhenFound() {
        // Arrange
        var entity = new CustomerEntity();
        entity.setId(1L);
        entity.setName("Diogenes");

        Mockito.when(customerRepository.findById(entity.getId())).thenReturn(Optional.of(entity));

        // Act
        var result = customerService.findById(entity.getId());

        Assertions.assertNotNull(result);
        Assertions.assertEquals(entity.getName(), result.getName());

        Mockito.verify(customerRepository).findById(entity.getId());
    }

    @Test
    @DisplayName("Deve lançar exceção quando ID do cliente não for encontrado")
    void shouldThrowExceptionWhenIdNotFound() {
        // Arrange
        Mockito.when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> customerService.findById(1L));
    }

    @Test
    @DisplayName("Deve retornar cliente quando Nome for encontrado")
    void shouldReturnNameWhenFound() {
        // Arrange
        var entity = new CustomerEntity();
        entity.setName("Diogenes");

        Mockito.when(customerRepository.findByNameIgnoreCase(entity.getName())).thenReturn(Optional.of(entity));

        // Act
        var result = customerService.findByName(entity.getName());

        Assertions.assertNotNull(result);
        Assertions.assertEquals(entity.getName(), result.getName());

        Mockito.verify(customerRepository).findByNameIgnoreCase("Diogenes");
    }

    @Test
    @DisplayName("Deve lançar exceção quando Nome do cliente não for encontrado")
    void shouldThrowExceptionWhenNameNotFound() {
        // Arrange
        Mockito.when(customerRepository.findByNameIgnoreCase("Diogenes")).thenReturn(Optional.empty());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> customerService.findByName("Diogenes"));
    }

    @Test
    @DisplayName("Deve retornar cliente quando Representante Legal for encontrado")
    void shouldReturnLegalRepresentativeWhenFound() {
        // Arrange
        var entity = new CustomerEntity();
        entity.setLegalRepresentative("Vivaldo");

        Mockito.when(customerRepository.findByLegalRepresentativeIgnoreCase(entity.getLegalRepresentative())).thenReturn(Optional.of(entity));

        // Act
        var result = customerService.findByLegalRepresentative(entity.getLegalRepresentative());

        Assertions.assertNotNull(result);
        Assertions.assertEquals(entity.getLegalRepresentative(), result.getLegalRepresentative());

        Mockito.verify(customerRepository).findByLegalRepresentativeIgnoreCase("Vivaldo");
    }

    @Test
    @DisplayName("Deve lançar exceção quando o representante legal não for encontrado")
    void shouldThrowExceptionWhenLegalRepresentativeNotFound() {
        // Arrange
        Mockito.when(customerRepository.findByLegalRepresentativeIgnoreCase("Vivaldo")).thenReturn(Optional.empty());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> customerService.findByLegalRepresentative("Vivaldo"));
    }

    @Test
    @DisplayName("Deve retornar cliente quando documento do representante legal for encontrado")
    void shouldReturnLegalRepresentativeDocumentWhenFound() {
        // Arrange
        var entity = new CustomerEntity();
        entity.setLegalRepresentativeDocument("11111111111");

        Mockito.when(customerRepository.findByLegalRepresentativeDocument(entity.getLegalRepresentativeDocument())).thenReturn(Optional.of(entity));

        // Act
        var result = customerService.findByLegalRepresentativeDocument(entity.getLegalRepresentativeDocument());

        Assertions.assertNotNull(result);
        Assertions.assertEquals(entity.getLegalRepresentativeDocument(), result.getLegalRepresentativeDocument());

        Mockito.verify(customerRepository).findByLegalRepresentativeDocument("11111111111");
    }

    @Test
    @DisplayName("Deve lançar exceção quando representante legal não for encontrado")
    void shouldThrowExceptionWhenLegalRepresentativeDocumentNotFound() {
        // Arrange
        Mockito.when(customerRepository.findByLegalRepresentativeDocument("11111111111")).thenReturn(Optional.empty());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> customerService.findByLegalRepresentativeDocument("11111111111"));
    }

    @Test
    @DisplayName("Deve retornar cliente quando telefone do cliente for encontrado")
    void shouldReturnPhoneWhenFound() {
        // Arrange
        var entity = new CustomerEntity();
        entity.setPhone("34999999999");

        Mockito.when(customerRepository.findByPhoneIgnoreCase(entity.getPhone())).thenReturn(Optional.of(entity));

        // Act
        var result = customerService.findByPhone(entity.getPhone());

        Assertions.assertNotNull(result);
        Assertions.assertEquals(entity.getPhone(), result.getPhone());

        Mockito.verify(customerRepository).findByPhoneIgnoreCase("34999999999");
    }

    @Test
    @DisplayName("Deve lançar exceção quando telefone do cliente não for encontrado")
    void shouldThrowExceptionWhenPhoneNotFound() {
        // Arrange
        Mockito.when(customerRepository.findByPhoneIgnoreCase("34999999999")).thenReturn(Optional.empty());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> customerService.findByPhone("34999999999"));
    }

    @Test
    @DisplayName("Deve retornar cliente quando email do cliente for encontrado")
    void shouldReturnEmailWhenFound() {
        // Arrange
        var entity = new CustomerEntity();
        entity.setEmail("email@test.com");

        Mockito.when(customerRepository.findByEmailIgnoreCase(entity.getEmail())).thenReturn(Optional.of(entity));

        // Act
        var result = customerService.findByEmail(entity.getEmail());

        Assertions.assertNotNull(result);
        Assertions.assertEquals(entity.getEmail(), result.getEmail());

        Mockito.verify(customerRepository).findByEmailIgnoreCase("email@test.com");
    }

    @Test
    @DisplayName("Deve lançar exceção quando telefone do cliente não for encontrado")
    void shouldThrowExceptionWhenEmailNotFound() {
        // Arrange
        Mockito.when(customerRepository.findByEmailIgnoreCase("email@test.com")).thenReturn(Optional.empty());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> customerService.findByEmail("email@test.com"));
    }

    @Test
    @DisplayName("Atualizando dados do cliente")
    void clientUpdateSuccessfully() {
        // Arrange
        var dto = new CustomerRequestDto("Diogenes", "Diogenes",
                "12345678925", "34999999999", "email@test.com", true);

        var entity = new CustomerEntity();
        entity.setId(1L);

        Mockito.when(customerRepository.findById(entity.getId())).thenReturn(Optional.of(entity));
        Mockito.when(customerRepository.save(Mockito.any())).thenReturn(entity);

        // Act
        var result = customerService.update(entity.getId(), dto);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto.getName(), result.getName());
        Assertions.assertEquals(dto.getLegalRepresentative(), result.getLegalRepresentative());
        Assertions.assertEquals(dto.getLegalRepresentativeDocument(), result.getLegalRepresentativeDocument());
        Assertions.assertEquals(dto.getLegalRepresentativeDocument(), result.getLegalRepresentativeDocument());
        Assertions.assertEquals(dto.getPhone(), result.getPhone());
        Assertions.assertEquals(dto.getEmail(), result.getEmail());

        Mockito.verify(customerRepository).findById(entity.getId());
        Mockito.verify(customerRepository).save(Mockito.any());
    }

    @Test
    @DisplayName("Deve Lançar exceção quando ID do cliente não for encontrado")
    void shouldThrowAnExceptionWhenClientIsNotFoundToUpdate() {
        // Arrange
        Mockito.when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> customerService.update(1L, new CustomerRequestDto()));
    }

    @Test
    @DisplayName("Atualizando dados parcial do cliente")
    void clientPartialUpdateSuccessfully() {
        // Arrange
        var dto = new CustomerRequestDto("Diogenes", "Diogenes",
                "12345678925", "34999999999", "email@test.com", true);

        var entity = new CustomerEntity();
        entity.setId(1L);

        Mockito.when(customerRepository.findById(entity.getId())).thenReturn(Optional.of(entity));
        Mockito.when(customerRepository.save(Mockito.any())).thenReturn(entity);

        // Act
        var result = customerService.partialUpdate(entity.getId(), dto);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(dto.getPhone(), result.getPhone());
        Assertions.assertEquals(dto.getEmail(), result.getEmail());

        Mockito.verify(customerRepository).findById(entity.getId());
        Mockito.verify(customerRepository).save(Mockito.any());
    }

    @Test
    @DisplayName("Deve desativar cliente quando ID for encontrado")
    void shouldDeactivateCustomerWhenFound() {

        // Arrange
        CustomerEntity entity = new CustomerEntity();
        entity.setActive(true);

        Mockito.when(customerRepository.findById(1L))
                .thenReturn(Optional.of(entity));

        // Act
        customerService.delete(1L);

        // Assert
        Assertions.assertFalse(entity.getActive());
    }

    @Test
    @DisplayName("Deve lançar exceção quando ID do cliente não for encontrado")
    void shouldThrowAnExceptionWhenIdIsNotFoundToDelete() {

        // Arrange
        Mockito.when(customerRepository.findById(1L))
                .thenReturn(Optional.empty());

        // Act + Assert
        Assertions.assertThrows(
                ElementNotFoundException.class,
                () -> customerService.delete(1L)
        );
    }
}