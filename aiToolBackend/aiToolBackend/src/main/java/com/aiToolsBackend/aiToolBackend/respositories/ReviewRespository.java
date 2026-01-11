package com.aiToolsBackend.aiToolBackend.respositories;

import com.aiToolsBackend.aiToolBackend.entities.Review;
import com.aiToolsBackend.aiToolBackend.entities.Tool;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface ReviewRespository extends JpaRepository<Review,Long> {
}
