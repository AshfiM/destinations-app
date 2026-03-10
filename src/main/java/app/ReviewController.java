package app;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/review")
public class ReviewController {
    private final ReviewService service;
    public ReviewController (ReviewService service) {
        this.service = service;
    }
    @PostMapping(value = "/insert",
    consumes = "application/json",
    produces = "application/json")
    public ResponseEntity<ReviewDTO> insertReview(@RequestBody ReviewDTO review) {
        System.out.println(review.getReview()+review.getDest_id());
        ReviewEntity reviewEntity = service.insertReview(review);
        ReviewDTO reviewIn = new ReviewDTO();
        reviewIn.setId(reviewEntity.getId());
        reviewIn.setDest_id(reviewEntity.getDestination().getId());
        reviewIn.setReview(reviewEntity.getReview());
        return ResponseEntity.ok(reviewIn);
    }

    @PostMapping("/get/{dest_id}")
    public ResponseEntity<List<ReviewDTO>> getAllReviews(@PathVariable Long dest_id) {
        List<ReviewEntity> reviews = service.getAllReviews(dest_id);
        List<ReviewDTO> reviewDTOS = new ArrayList<>();
        for (ReviewEntity review: reviews) {
            ReviewDTO reviewDTO = new ReviewDTO();
            reviewDTO.setId(review.getId());
            reviewDTO.setDest_id(review.getDestination().getId());
            reviewDTO.setReview(review.getReview());
            reviewDTOS.add(reviewDTO);
        }
        return ResponseEntity.ok(reviewDTOS);
    }
}
