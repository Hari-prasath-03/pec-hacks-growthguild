package tech.hariprasath.productservice.schema;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "products")
public class ProductSchema {

    @Id
    private String id;
    private String userId;

    private String title;
    private String description;
    private String country;
    private Double price;
    private String story;

    private List<String> images;

    private Category category;
    private Attributes attributes;

    @Field("confidence_flags")
    private ConfidenceFlags confidenceFlags;

    private List<String> usage;
    private List<String> features;

    @Field("care_instructions")
    private List<String> careInstructions;

    @Field("search_keyword")
    private List<String> searchKeyword;

    @Field("package_contents")
    private List<String> packageContents;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Category {
        private String primary;
        private String secondary;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Attributes {
        private String material;
        private Color color;
        private Integer capacityMl;
        private Dimensions dimensions;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Color {
        private String primary;
        private String secondary;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Dimensions {
        private Double heightCm;
        private Double widthCm;
        private Double depthCm;
        private String shape;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ConfidenceFlags {
        private String capacity;
        private String dimensions;
    }
}
