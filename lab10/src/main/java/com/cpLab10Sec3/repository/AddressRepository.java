package com.cpLab10Sec3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cpLab10Sec3.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {}

