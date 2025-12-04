package com.southdragon.spring_boot_mongodb_tutorial.repository;

import com.southdragon.spring_boot_mongodb_tutorial.model.Expense;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExpenseRepository extends MongoRepository<Expense, String> {
//
//    @Query("{'name' : ?0 , 'amount': ?1}")
//    Optional<Expense> findByExpenseName(String expenseName, String amount);

    @Query("{'name' : ?0}")
    Optional<Expense> findByExpenseName(String name);
}
