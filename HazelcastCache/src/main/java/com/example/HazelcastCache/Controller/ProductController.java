package com.example.HazelcastCache.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HazelcastCache.entity.Product;
import com.example.HazelcastCache.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired
	private ProductService productService;

	@PostMapping
	public ResponseEntity<Product> create(@RequestBody Product product) {
		Product response = productService.saveProduct(product);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Product> get(@PathVariable Long id) {
		Product response = productService.getProductById(id);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		productService.deleteById(id);
		return ResponseEntity.ok("Product deleted Successfully");
	}

	@DeleteMapping("/cache/clear")
	public ResponseEntity<String> clearCache() {
		productService.clearAllcahe();
		return ResponseEntity.ok("All cache cleared");
	}

}
