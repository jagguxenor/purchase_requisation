
package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.PRLine;

public interface PRLineRepository
        extends JpaRepository<PRLine, Long> {
}