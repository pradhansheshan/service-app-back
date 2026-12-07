package com.hs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hs.entity.ServiceDetails;

@Repository 
public interface ServiceDetailsRepository extends JpaRepository<ServiceDetails, Integer> {
    
    

}
