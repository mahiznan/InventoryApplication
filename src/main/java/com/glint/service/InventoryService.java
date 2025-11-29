package com.glint.service;

import com.glint.dao.InventoryDao;
import com.glint.dto.Product;

import java.util.List;

public class InventoryService {

    private final InventoryDao dao;

    public InventoryService() {
        this.dao = new InventoryDao();
    }

    public Product addProduct(Product product) {
        dao.addProduct(product);
        return product;
    }

    public List<Product> listAllProducts(){
        return dao.listAllProducts();
    }

}


