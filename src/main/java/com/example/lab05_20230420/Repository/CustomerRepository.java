package com.example.lab05_20230420.Repository;

import com.example.lab05_20230420.Entity.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends CrudRepository<Customer,Integer> {
    boolean existsByDocument(String document);

    boolean existsByDocumentAndIdNot(String document, Integer id);
}
