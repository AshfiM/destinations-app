package app;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {
    private final ReviewRepository repository;
    private final DestinationsRepository destinationsRepository;

    public ReviewService(ReviewRepository repository, DestinationsRepository destinationsRepository) {
        this.repository = repository;
        this.destinationsRepository = destinationsRepository;
    }

    public List<ReviewEntity> getReviews() {
        return repository.findAll();
    }
    public ReviewEntity insertReview(ReviewDTO review){
        ReviewEntity reviewEntity = new ReviewEntity();
        DestinationEntity destination = destinationsRepository.findById(review.getDest_id())
                .orElseThrow(() -> new RuntimeException("invalid dest_id"));
        reviewEntity.setDestination(destination);
        reviewEntity.setReview(review.getReview());
        return repository.save(reviewEntity);
    }

    public List<ReviewEntity> getAllReviews(Long dest_id) {
        return repository.findByDestination_Id(dest_id);
    }

    public ReviewEntity updateReview(Long id, ReviewDTO reviewDTO) {
        ReviewEntity review = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Invalid Id")
        );
        review.setReview(reviewDTO.getReview());
        return repository.save(review);
    }

    public void deleteReview(Long id) {
        ReviewEntity review = repository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Invalid Id")
        );
        repository.delete(review);
    }
}
