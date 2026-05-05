package com.prakash.Ecommerce_Multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	
	
	User findByEmail(String email);

}
