package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.entity.CustomerEntity;
import com.devdioge.valhallafinance.exception.DuplicateElementException;
import com.devdioge.valhallafinance.exception.ElementNotFoundException;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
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
    void clientCreatedSuccessfully() {
        // Arrange
        var dto = new CustomerDto(null, "Diogenes", "Diogenes",
                "12345678925", "34999999999", "email@test.com", new ArrayList<>());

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
        Assertions.assertEquals("Diogenes", result.getName());
        Assertions.assertEquals("email@test.com", result.getEmail());

    }

    @Test
    void throwExceptionWhenNameAlreadyExists() {
        // Arrange
        var dto = new CustomerDto(null, "Diogenes", "Diogenes",
                "12345678925", "34999999999", "email@test.com", new ArrayList<>());

        var entity = new CustomerEntity();
        entity.setId(1L);
        entity.setName(dto.getName());

        Mockito.when(customerRepository.existsByName(dto.getName())).thenReturn(true);

        // Act + Assert
        Assertions.assertThrows(DuplicateElementException.class, () -> customerService.create(dto));
    }

    @Test
    void throwExceptionWhenDocumentAlreadyExists() {
        // Arrange
        var dto = new CustomerDto(null, "Diogenes", "Diogenes",
                "12345678925", "34999999999", "email@test.com", new ArrayList<>());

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
    void shouldReturnIdWhenFound() {
        // Arrange
        var entity = new CustomerEntity();
        entity.setId(1L);
        entity.setName("Diogenes");

        Mockito.when(customerRepository.findById(entity.getId())).thenReturn(Optional.of(entity));

        // Act
        var result = customerService.findById(1L);

        Assertions.assertNotNull(result);
        Assertions.assertEquals("Diogenes", result.getName());
    }

    @Test
    void shouldThrowExceptionWhenIdNotFound() {
        // Arrange
        Mockito.when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> customerService.findById(1L));
    }

    @Test
    void shouldReturnIdWhenFoundToDelete() {
        // Arrange
        Mockito.when(customerRepository.existsById(1L)).thenReturn(true);

        // Act
        customerService.delete(1L);

        // Assert
        Mockito.verify(customerRepository).deleteById(1L);

    }

    @Test
    void shouldThrowAnexceptionWhenIdIsNotFoundToDelete() {
        // Arrange
        Mockito.when(customerRepository.existsById(1L)).thenReturn(false);

        // Act + Assert
        Assertions.assertThrows(ElementNotFoundException.class, () -> customerService.delete(1L));
    }

}