package tech.hariprasath.productservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import tech.hariprasath.productservice.schema.ProductSchema;

import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<ProductSchema, String> {

    List<ProductSchema> findByUserId(String userId);

    boolean existsById(String id);
}
