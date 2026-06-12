package com.udacity.jdnd.course3.critter.data;

import com.udacity.jdnd.course3.critter.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Data access for Customer entities. Spring Data JPA supplies the standard CRUD
 * operations, which is all the customer table needs.
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
