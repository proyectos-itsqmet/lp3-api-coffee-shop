package com.itsqmet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.itsqmet.entity.Product;

@Repository
public interface CoffeeShopRepository extends JpaRepository<Product, Long> {

}
