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

    @GetMapping("/all")
    public List<ReviewDTO> getAllReviews() {
        return service.getReviews().stream().
                map(review -> new ReviewDTO(
                        review.getDestination().getId(),
                        review.getId(),
                        review.getReview()))
                .toList();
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

    @GetMapping("/get/{dest_id}")
    public ResponseEntity<List<ReviewDTO>> getAllReviewsById(@PathVariable Long dest_id) {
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

    @PutMapping(value = "/{id}",
    consumes = "application/json",
    produces = "application/json")
    public ResponseEntity<ReviewDTO> updateReview(@PathVariable Long id, @RequestBody ReviewDTO review) {
        ReviewEntity updateReview = service.updateReview(id, review);
        ReviewDTO reviewDTO = new ReviewDTO(updateReview.getDestination().getId(),
                updateReview.getId(), updateReview.getReview());
        return ResponseEntity.ok(reviewDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ReviewDTO> deleteReview(@PathVariable Long id) {
        service.deleteReview(id);
        return ResponseEntity.noContent().build();
    }
}


