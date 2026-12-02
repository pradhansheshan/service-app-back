package com.hs.repository;

import com.hs.entity.ListOfJobs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListOfJobsRepository extends JpaRepository<ListOfJobs, Integer> {
}
