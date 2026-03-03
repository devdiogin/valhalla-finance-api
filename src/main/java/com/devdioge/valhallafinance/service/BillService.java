package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    // Buscar todos faturamento pelo Id do Cliente
    public List<BillDto> findByCustomerId(Long id) {
        return billRepository.findByCustomerId(id)
                .stream().map(b -> new BillDto(b.getId(), b.getDuoDate(),
                        b.getAmount(), b.getPaymentDate(), b.getStatus(), b.getPaymentMethod()))
                .toList();
    }
}
