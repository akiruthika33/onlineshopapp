package com.maveric.onlineshop.services;

import com.maveric.onlineshop.pojos.Product;
import com.maveric.onlineshop.exceptions.ProductDetailsNotFoundException;
import java.util.List;

public interface ProductServices {
    
    Product acceptProductDetails(Product product);
    
    Product getProductDetails(int id) throws ProductDetailsNotFoundException;
    
    void updateProductDetails(Product product) throws ProductDetailsNotFoundException;
    
    void removeProductDetails(int id) throws ProductDetailsNotFoundException;
    
    List<Product> getAllProductDetails();
    
    List<Product> getProductDetailsWithRating(int rating);
    
    List<Product> getProductDetailsWithNameContain(String word);
    
    Product getProductDetailsWithName(String name) throws ProductDetailsNotFoundException;
}