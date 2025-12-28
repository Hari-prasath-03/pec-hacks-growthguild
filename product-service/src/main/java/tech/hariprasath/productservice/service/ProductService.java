package tech.hariprasath.productservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.hariprasath.productservice.dto.ProductRequest;
import tech.hariprasath.productservice.dto.ProductResponse;
import tech.hariprasath.productservice.repository.ProductRepository;
import tech.hariprasath.productservice.schema.ProductSchema;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponse addProduct(String email, ProductRequest request) {
        ProductSchema product = toProductSchema(email, request);
        return toProductResponse(productRepository.save(product));
    }

    public ProductResponse updateProduct(String productId, ProductRequest request) {
        ProductSchema existing = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        updateSchema(existing, request);
        return toProductResponse(productRepository.save(existing));
    }

    public List<ProductResponse> getAllProducts(String email) {
        List<ProductSchema> products = productRepository.findByUserId(email);
        return products.stream().map(this::toProductResponse).toList();
    }

    private ProductSchema toProductSchema(String email, ProductRequest req) {
        return ProductSchema.builder()
                .userId(email)
                .title(req.getTitle())
                .description(req.getDescription())
                .country(req.getCountry())
                .price(req.getPrice())
                .story(req.getStory())
                .images(req.getImages())
                .category(req.getCategory())
                .attributes(req.getAttributes())
                .confidenceFlags(req.getConfidenceFlags())
                .usage(req.getUsage())
                .features(req.getFeatures())
                .careInstructions(req.getCareInstructions())
                .searchKeyword(req.getSearchKeyword())
                .packageContents(req.getPackageContents())
                .build();
    }

    private void updateSchema(ProductSchema schema, ProductRequest req) {
        schema.setTitle(req.getTitle());
        schema.setDescription(req.getDescription());
        schema.setCountry(req.getCountry());
        schema.setPrice(req.getPrice());
        schema.setStory(req.getStory());
        schema.setImages(req.getImages());
        schema.setCategory(req.getCategory());
        schema.setAttributes(req.getAttributes());
        schema.setConfidenceFlags(req.getConfidenceFlags());
        schema.setUsage(req.getUsage());
        schema.setFeatures(req.getFeatures());
        schema.setCareInstructions(req.getCareInstructions());
        schema.setSearchKeyword(req.getSearchKeyword());
        schema.setPackageContents(req.getPackageContents());
    }

    private ProductResponse toProductResponse(ProductSchema product) {
        return ProductResponse.builder()
                .id(product.getId())
                .title(product.getTitle())
                .description(product.getDescription())
                .country(product.getCountry())
                .price(product.getPrice())
                .story(product.getStory())
                .images(product.getImages())
                .category(product.getCategory())
                .attributes(product.getAttributes())
                .confidenceFlags(product.getConfidenceFlags())
                .usage(product.getUsage())
                .features(product.getFeatures())
                .careInstructions(product.getCareInstructions())
                .searchKeywords(product.getSearchKeyword())
                .packageContents(product.getPackageContents())
                .build();
    }

    public void deleteById(String productId) {
        if (!productRepository.existsById(productId)) {
            throw new RuntimeException("Product not found");
        }
        productRepository.deleteById(productId);
    }


}
