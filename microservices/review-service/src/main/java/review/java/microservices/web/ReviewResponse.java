package review.java.microservices.web;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReviewResponse {
    private String id;
    // Add other response related object data
}
