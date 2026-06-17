package com.wipro.dao;
 
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.wipro.entity.Recommendation;
 
public interface RecommendationRepository extends JpaRepository<Recommendation,Long>{
 
    List<Recommendation> findByTags(String tags);
}