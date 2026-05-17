// ===========================
// REPOSITORIES
// ===========================

// File: Repository/PRHeaderRepository.java

package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.PRHeader;

public interface PRHeaderRepository
        extends JpaRepository<PRHeader, Long> {
}