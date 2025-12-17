package com.pdv.api.controller;

import com.pdv.api.model.PaymentMethod;
import com.pdv.api.repository.PaymentMethodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/payment-methods")
public class PaymentMethodController {

    @Autowired
    private PaymentMethodRepository repository;

    @GetMapping
    public List<PaymentMethod> getAll() {
        return repository.findAll();
    }
}
