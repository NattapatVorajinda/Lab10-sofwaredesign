package com.cpLab10Sec3.service;

import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.cpLab10Sec3.DTO.AddressResponse;
import com.cpLab10Sec3.DTO.CustomerRequest;
import com.cpLab10Sec3.DTO.CustomerResponse;
import com.cpLab10Sec3.entity.Address;
import com.cpLab10Sec3.entity.Customer;
import com.cpLab10Sec3.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    // สร้างลูกค้าใหม่
    @Transactional
    public CustomerResponse create(CustomerRequest req) {
        Customer c = new Customer();
        c.setName(req.name());
        c.setEmail(req.email());

        Address a = new Address();
        a.setLine1(req.address().line1());
        a.setLine2(req.address().line2());
        a.setCity(req.address().city());
        a.setState(req.address().state());
        a.setPostalCode(req.address().postalCode());
        a.setCountry(req.address().country());

        c.setAddress(a);                // sets both sides; cascade persists Address
        Customer saved = repo.save(c);  // save once

        Address sa = saved.getAddress();
        return new CustomerResponse(
            saved.getId(), saved.getName(), saved.getEmail(),
            new AddressResponse(sa.getId(), sa.getLine1(), sa.getLine2(),
                                sa.getCity(), sa.getState(), sa.getPostalCode(), sa.getCountry())
        );
    }

    // ดึงลูกค้าตาม id
    @Transactional(readOnly = true)
    public CustomerResponse get(Long id) {
        Customer c = repo.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer %d not found".formatted(id)));
        Address a = c.getAddress();
        return new CustomerResponse(
            c.getId(), c.getName(), c.getEmail(),
            new AddressResponse(a.getId(), a.getLine1(), a.getLine2(), a.getCity(),
                                a.getState(), a.getPostalCode(), a.getCountry()));
    }

    // ดึงลูกค้าทั้งหมด
    @Transactional(readOnly = true)
    public List<CustomerResponse> getAll() {
        return StreamSupport.stream(repo.findAll().spliterator(), false)
                .map(c -> {
                    Address a = c.getAddress();
                    return new CustomerResponse(
                            c.getId(), c.getName(), c.getEmail(),
                            new AddressResponse(
                                    a.getId(), a.getLine1(), a.getLine2(),
                                    a.getCity(), a.getState(), a.getPostalCode(), a.getCountry()
                            )
                    );
                })
                .toList();
    }
}
