package com.glint;

import com.glint.dto.Product;
import com.glint.service.InventoryService;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        InventoryService inventoryService = new InventoryService();
        Product product1 = new Product(1, "Apple", "Fruit", 10.00, 100);
        Product product2 = new Product(1, "Iphone", "Mobile", 1000.00, 10);
        inventoryService.addProduct(product1);
        inventoryService.addProduct(product2);

        List<Product> dbProducts = inventoryService.listAllProducts();

        for (Product product : dbProducts) {
            System.out.println(product.getName());
        }
    }
}