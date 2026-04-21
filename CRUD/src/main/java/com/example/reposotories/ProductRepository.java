package main.java.com.example.reposotories;

import java.util.Optional;

import main.java.com.example.models.Products;

public interface ProductRepository {
	Optional<Products> findById(long id);
	void save(Products product);
}
