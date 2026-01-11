package com.aiToolsBackend.aiToolBackend.respositories;

import com.aiToolsBackend.aiToolBackend.entities.Tool;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface ToolRespository extends JpaRepository<Tool,Long> {

}
