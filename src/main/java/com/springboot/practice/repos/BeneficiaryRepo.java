package com.springboot.practice.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.practice.models.Beneficiary;

@Repository
public interface BeneficiaryRepo extends JpaRepository<Beneficiary, Long> {

}
