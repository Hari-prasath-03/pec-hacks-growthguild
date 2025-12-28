package tech.hariprasath.productservice.dto;

import lombok.*;

import static tech.hariprasath.productservice.schema.ProductSchema.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {

    private String id;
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
    private List<String> searchKeywords;
    private List<String> packageContents;
}
