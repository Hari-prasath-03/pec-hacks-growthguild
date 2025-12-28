package tech.hariprasath.productservice.dto;

import lombok.*;

import java.util.List;

import static tech.hariprasath.productservice.schema.ProductSchema.*;

@Data
public class ProductRequest {

    private String title;
    private String description;
    private String country;
    private Double price;
    private String story;
    private List<String> images;
    private Category category;
    private Attributes attributes;
    private ConfidenceFlags confidenceFlags;
    private List<String> usage;
    private List<String> features;
    private List<String> careInstructions;
    private List<String> searchKeyword;
    private List<String> packageContents;
}
