package com.wipro.dao;
 


import org.springframework.data.jpa.repository.JpaRepository;
import com.wipro.entity.Question;
 
public interface QuestionRepository extends JpaRepository<Question,Long>{
 
    
}