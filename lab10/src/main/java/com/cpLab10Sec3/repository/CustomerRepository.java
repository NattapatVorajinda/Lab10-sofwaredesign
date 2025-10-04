package com.cpLab10Sec3.repository;
import org.springframework.data.repository.CrudRepository;

import com.cpLab10Sec3.entity.*;
public interface CustomerRepository extends CrudRepository<Customer,Long> {

}
