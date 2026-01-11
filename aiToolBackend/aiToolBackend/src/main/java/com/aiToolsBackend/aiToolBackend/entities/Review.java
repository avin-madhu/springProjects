package com.aiToolsBackend.aiToolBackend.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long ID;

    private Long toolId;
    private Byte userRating;
    private String comment;
    private String status;

    @Override
    public String toString() {
        return "Review [" +
                "ID=" + ID +
                ", Rating=" + userRating +
                ", Status=" + status +
                ", Comment='" + (comment != null && comment.length() > 20 ?
                comment.substring(0, 20) + "..." : comment) + '\'' +
                ']';
    }
}
