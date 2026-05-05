package com.prakash.Ecommerce_Multivendor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.Ecommerce_Multivendor.entity.VerificationCode;

@Repository
public interface VerificationCodeRepository extends JpaRepository<VerificationCode, Long>{

	VerificationCode findByEmail(String email);
	VerificationCode findByOtp(String otp);
}
