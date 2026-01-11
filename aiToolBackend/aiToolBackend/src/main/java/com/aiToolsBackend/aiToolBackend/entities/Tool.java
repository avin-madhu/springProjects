package com.aiToolsBackend.aiToolBackend.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Tool {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long ID;

    private String name;
    private String useCase;
    private String category;
    private String priceType;
    private Byte rating;

    @Override
    public String toString() {
        return "Tool [" +
                "ID=" + ID +
                ", Name='" + name + '\'' +
                ", Category='" + category + '\'' +
                ", Price='" + priceType + '\'' +
                ", Rating=" + rating + "/5" +
                ']';
    }
}
