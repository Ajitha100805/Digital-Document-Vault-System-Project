package com.examly.springapp.repository;

import org.springframework.data.domain.Pageable;   

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import com.examly.springapp.entity.Document;

public interface DocumentRepo extends JpaRepository<Document, Long> {

    public Page<Document> findAll(Pageable pageable);
    
}
