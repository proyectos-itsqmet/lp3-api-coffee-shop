package com.itsqmet.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itsqmet.entity.Product;
import com.itsqmet.service.CoffeeShopService;

@RestController
@RequestMapping("/api")
public class coffeeShopController {
    @Autowired
    private CoffeeShopService coffeeShopService;

    private List<Product> products;

    @GetMapping
    public List<Product> listarProductos() {
        products = coffeeShopService.mostrarProducto();
        return products;
    }
}
