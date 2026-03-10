package app;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {

    public List<ReviewEntity> findByDestination_Id(Long dest_id);
}
