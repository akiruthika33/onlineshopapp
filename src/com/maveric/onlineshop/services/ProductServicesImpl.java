package com.maveric.onlineshop.services;

import com.maveric.onlineshop.pojos.Product;
import com.maveric.onlineshop.exceptions.ProductDetailsNotFoundException;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class ProductServicesImpl implements ProductServices {
    
    private static Map<Integer, Product> productDetails = new HashMap<>();

    @Override
    public Product acceptProductDetails(Product product) {
        productDetails.put(product.getId(), product);
        return product;
    }

    @Override
    public Product getProductDetails(int id) throws ProductDetailsNotFoundException {
        Product product = productDetails.get(id);
        if (product == null) {
            throw new ProductDetailsNotFoundException("Product with ID " + id + " not found");
        }
        return product;
    }

    @Override
    public void updateProductDetails(Product product) throws ProductDetailsNotFoundException {
        if (!productDetails.containsKey(product.getId())) {
            throw new ProductDetailsNotFoundException("Product with ID " + product.getId() + " not found");
        }
        productDetails.put(product.getId(), product);
    }

    @Override
    public void removeProductDetails(int id) throws ProductDetailsNotFoundException {
        if (!productDetails.containsKey(id)) {
            throw new ProductDetailsNotFoundException("Product with ID " + id + " not found");
        }
        productDetails.remove(id);
    }

    @Override
    public List<Product> getAllProductDetails() {
        return new ArrayList<>(productDetails.values());
    }

    @Override
    public List<Product> getProductDetailsWithRating(int rating) {
        return productDetails.values().stream()
                .filter(product -> product.getStarRating() == rating)
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> getProductDetailsWithNameContain(String word) {
        return productDetails.values().stream()
                .filter(product -> product.getName().toLowerCase().contains(word.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public Product getProductDetailsWithName(String name) throws ProductDetailsNotFoundException {
        return productDetails.values().stream()
                .filter(product -> product.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new ProductDetailsNotFoundException("Product with name '" + name + "' not found"));
    }
}