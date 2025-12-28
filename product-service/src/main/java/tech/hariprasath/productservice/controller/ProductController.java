package tech.hariprasath.productservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.hariprasath.productservice.dto.ProductRequest;
import tech.hariprasath.productservice.dto.ProductResponse;
import tech.hariprasath.productservice.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> addProduct(
            @RequestHeader("X-User-Email") String email,
            @RequestBody ProductRequest request
    ) {
        ProductResponse response = productService.addProduct(email, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable String productId,
            @RequestBody ProductRequest request
    ) {
        ProductResponse response = productService.updateProduct(productId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{productId}")
    public void deleteProduct(@PathVariable String productId) {
        productService.deleteById(productId);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProductResponse>> getAllProducts(@RequestHeader("X-User-Email") String email) {
        return ResponseEntity.ok().body(productService.getAllProducts(email));
    }
}
