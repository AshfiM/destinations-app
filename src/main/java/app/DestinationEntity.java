package app;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;

@Entity(name = "destinations")
public class DestinationEntity {

    @Id
    private Long Id;
    @Column
    private String name;

    @OneToMany(mappedBy = "destination")
    private ArrayList<ReviewEntity> reviews;

    public DestinationEntity (){}

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
