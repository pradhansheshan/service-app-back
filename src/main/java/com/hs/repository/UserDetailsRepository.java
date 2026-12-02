package com.hs.repository;

import com.hs.entity.UserDetails;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDetailsRepository extends JpaRepository<UserDetails, Integer> {

    Optional<UserDetails> findByVinNo(String vinNo);

}
