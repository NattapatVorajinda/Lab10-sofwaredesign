package com.cpLab10Sec3.webapi;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.cpLab10Sec3.DTO.*;
import com.cpLab10Sec3.service.CustomerService;


@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

    private final CustomerService service;

    public CustomerRestController(CustomerService service) { 
        this.service = service; 
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse create(@RequestBody @Validated CustomerRequest req) {
        return service.create(req);
    }

    @GetMapping("/{id}")
    public CustomerResponse get(@PathVariable Long id) {
        return service.get(id);
    }
    @GetMapping
    public List<CustomerResponse> getAll() {
        return service.getAll();
    }
}


