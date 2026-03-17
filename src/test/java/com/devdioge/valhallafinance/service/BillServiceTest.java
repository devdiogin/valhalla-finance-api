package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.repository.BillRepository;
import com.devdioge.valhallafinance.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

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
        billService = new BillService(billRepository, modelMapper);
    }

    @Test
    void billCreatedSuccessfully() {

    }

}