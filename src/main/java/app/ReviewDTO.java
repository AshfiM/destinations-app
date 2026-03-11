package app;

public class ReviewDTO {
    private Long dest_id;
    private Long id;
    private String review;

    public ReviewDTO( ){

    }
    public ReviewDTO (Long dest_id, Long id, String review) {
        this.id = id;
        this.review = review;
        this.dest_id = dest_id;
    }
    public Long getDest_id() {
        return dest_id;
    }

    public void setDest_id(Long dest_id) {
        this.dest_id = dest_id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }
}
