package com.devdioge.valhallafinance.service;

import com.devdioge.valhallafinance.entity.BillEntity;
import com.devdioge.valhallafinance.enums.BillingStatus;
import com.devdioge.valhallafinance.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NextBillsService {

    @Autowired
    private BillRepository billRepository;

    public void generationNextBills(BillEntity bill) {
        BillEntity newBill = new BillEntity();
        newBill.setDueDate(bill.getDueDate().plusMonths(1));
        newBill.setAmount(bill.getAmount());
        newBill.setStatus(BillingStatus.PENDING);
        newBill.setCustomer(bill.getCustomer());

        billRepository.save(newBill);
    }
}
