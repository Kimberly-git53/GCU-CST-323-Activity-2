package com.audiobooks.audiobooks_manager.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.audiobooks.audiobooks_manager.model.Audiobook;
import org.springframework.stereotype.Repository;

@Repository
public interface AudiobookRepository extends JpaRepository<Audiobook, Long> {
    
}
