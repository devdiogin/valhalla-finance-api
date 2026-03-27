package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.model.BillEntity;
import com.devdioge.valhallafinance.model.enums.BillingStatus;
import com.devdioge.valhallafinance.repository.BillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class NextBillsService {

    private final BillRepository billRepository;

    public void generationNextBills(BillEntity bill) {
        BillEntity newBill = new BillEntity();
        newBill.setDueDate(bill.getDueDate().plusMonths(1));
        newBill.setAmount(bill.getAmount());
        newBill.setStatus(BillingStatus.PENDING);
        newBill.setCustomer(bill.getCustomer());

        billRepository.save(newBill);
    }
}
