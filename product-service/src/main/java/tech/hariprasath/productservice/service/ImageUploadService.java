package tech.hariprasath.productservice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Base64;
import java.util.List;
import java.util.Map;

@Service
public class ImageUploadService {

    @Value("${cloudflare.account.id}")
    private String accountId;

    @Value("${cloudflare.api.token}")
    private String apiToken;

    public String uploadBase64ToCloudflare(String base64Image) {
        String base64Content = base64Image.contains(",") ? base64Image.split(",")[1] : base64Image;
        byte[] imageBytes = Base64.getDecoder().decode(base64Content);

        String url = "https://api.cloudflare.com/client/v4/accounts/" + accountId + "/images/v1";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.setBearerAuth(apiToken);

        ByteArrayResource fileResource = new ByteArrayResource(imageBytes) {
            @Override
            public String getFilename() {
                return "upload.jpg";
            }
        };

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", fileResource);

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(url, requestEntity, Map.class);

            Map<String, Object> bodyResponse = response.getBody();
            if (bodyResponse != null && (boolean) bodyResponse.get("success")) {
                Map<String, Object> result = (Map<String, Object>) bodyResponse.get("result");
                List<String> variants = (List<String>) result.get("variants");
                return variants.get(0);
            }
            throw new RuntimeException("Upload failed: " + bodyResponse);
        } catch (Exception e) {
            throw new RuntimeException("Cloudflare API error: " + e.getMessage());
        }
    }
}