package com.hs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hs.entity.ServiceDetails;

@Repository 
public interface ServiceDetailsRepository extends JpaRepository<ServiceDetails, Integer> {
    
    @Query(value = "SELECT sum(price) FROM service_details where jc_number = :jcNumber", nativeQuery = true)
    Integer getTotalPriceOfService(@Param("jcNumber") String jcNumber);

}
