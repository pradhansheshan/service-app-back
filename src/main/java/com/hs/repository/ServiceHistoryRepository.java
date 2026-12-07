package com.hs.repository;

import com.hs.entity.ServiceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ServiceHistoryRepository extends JpaRepository<ServiceHistory, Integer> {

    @Query(value = "select jc_number from service_history order by id desc limit 1", nativeQuery = true)
    String findLastJcNumber();

    ServiceHistory findByJcNumber(String jcNumber);

}
