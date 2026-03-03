package com.devdioge.valhallafinance.controller;

import com.devdioge.valhallafinance.dto.CustomerDto;
import com.devdioge.valhallafinance.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping
    public Page<CustomerDto> findAll(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return customerService.findAll(pageable);
    }

    @GetMapping("/{id}")
    public CustomerDto findById(@PathVariable Long id) {
        return customerService.findById(id);
    }

    @GetMapping("/{name}")
    public CustomerDto findByName(@PathVariable String name) {
        return customerService.findByName(name);
    }

    @GetMapping("/{legalRepresentative}")
    public CustomerDto findByLegalRepresentative(@PathVariable String legalRepresentative) {
        return customerService.findByLegalRepresentative(legalRepresentative);
    }

    @GetMapping("/{phone}")
    public CustomerDto findByPhone(@PathVariable String phone) {
        return customerService.findByPhone(phone);
    }
}
