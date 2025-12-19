package com.JAVAtraining.FirstApplication.repositories;

import com.JAVAtraining.FirstApplication.models.Reels;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// The @Repository annotation is optional but good practice
@Repository 
// Extend JpaRepository, specifying the Entity type (Reels) and the Primary Key type (Integer)
public interface ReelsRepository extends JpaRepository<Reels, Integer> {
    
    // Spring now automatically provides methods like:
    // save(Reels entity)
    // findAll()
    // findById(Integer id)
    // delete(Reels entity)

    // You can also add custom methods here, e.g.:
    // List<Reels> findByLikesGreaterThan(int likes);
}
