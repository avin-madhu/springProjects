package com.springMongoDB.springMongoDB;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document(collection = "todos")
public class Todo {

    @Id
    private String id;

    @NotBlank
    private String title;

    private boolean completed = false;
    private boolean deleted = false;

    @CreatedDate
    private LocalDate createdDate;

    @LastModifiedDate
    private LocalDate LastModifiedDate;

    @Version
    private Long version;
}
