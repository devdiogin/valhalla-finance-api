package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.BillDto;
import com.devdioge.valhallafinance.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;

    @GetMapping("/{id}/billings")
    public List<BillDto> findByCustomerId(@PathVariable Long id) {
        return billService.findByCustomerId(id);
    }
}
