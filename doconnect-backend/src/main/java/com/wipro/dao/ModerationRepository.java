package com.wipro.dao;
 
import org.springframework.data.jpa.repository.JpaRepository;
import com.wipro.entity.ModerationLog;
 
public interface ModerationRepository extends JpaRepository<ModerationLog,Long>{
	
}