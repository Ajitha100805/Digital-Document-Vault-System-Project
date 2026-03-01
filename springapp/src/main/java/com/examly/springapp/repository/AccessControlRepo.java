package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.entity.AccessControl;

public interface AccessControlRepo extends JpaRepository<AccessControl, Long> {
}
