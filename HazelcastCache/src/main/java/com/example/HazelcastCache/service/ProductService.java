package com.example.HazelcastCache.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.HazelcastCache.entity.Product;
import com.example.HazelcastCache.repository.ProductRepository;

@Service
public class ProductService {

	private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

	@Autowired
	private ProductRepository productRepository;

	// Save product to DB and update cache
	@CachePut(value = "products", key = "#result.id")
	public Product saveProduct(Product product) {
		Product saved = productRepository.save(product);
		logger.info("Product saved in DB and cached: {}", saved);
		return saved;
	}

	// Fetch from cache (if present), otherwise from DB
	@Cacheable(value = "products", key = "#id")
	public Product getProductById(Long id) {
		logger.info("Fetching product from DB for ID: {}", id);
		return productRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
	}

	// Delete from DB and evict from cache
	@CacheEvict(value = "products", key = "#id")
	public void deleteById(Long id) {
		if (!productRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
		}
		productRepository.deleteById(id);
		logger.info("Product deleted from DB and cache evicted for ID: {}", id);
	}

	// Clear all cached entries
	@CacheEvict(value = "products", allEntries = true)
	public void clearAllcahe() {
		logger.info("All product caches cleared");
	}
}
