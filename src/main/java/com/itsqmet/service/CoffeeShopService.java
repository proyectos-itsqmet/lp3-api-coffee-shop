package com.itsqmet.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itsqmet.entity.Product;
import com.itsqmet.repository.CoffeeShopRepository;

@Service
public class CoffeeShopService {
    @Autowired
    private CoffeeShopRepository coffeeShopRepository;

    public List<Product> mostrarProducto() {
        return coffeeShopRepository.findAll();
    }
}
