package com.springboot.practice.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.practice.models.Beneficiary;
import com.springboot.practice.repos.BeneficiaryRepo;

import lombok.RequiredArgsConstructor;

@Service
public class BeneficiaryService {

	@Autowired
	private BeneficiaryRepo beneficiaryRepo;
	
	public Beneficiary saveBeneficiary(Beneficiary beneficiary) {
		Beneficiary savedBeneficiary = beneficiaryRepo.save(beneficiary);
		return savedBeneficiary;
	}
	
	public Beneficiary getBeneficiary(Long id) {
		Beneficiary beneficiary = beneficiaryRepo.findById(id).get();
		return beneficiary;
	}
	
	public List<Beneficiary> getAllBeneficiaries(){
		return beneficiaryRepo.findAll();
	}
	
	public Beneficiary updateBeneficiary(Long id,Beneficiary beneficiary) {
		Beneficiary existingBeneficiary = beneficiaryRepo.findById(id).get();
		existingBeneficiary.setAge(beneficiary.getAge());
		existingBeneficiary.setName(beneficiary.getName());
		existingBeneficiary.setVaccineType(beneficiary.getVaccineType());
		existingBeneficiary.setVaccinated(beneficiary.isVaccinated());
		
		Beneficiary UpdatedBeneficiary = beneficiaryRepo.save(existingBeneficiary);
		
		return UpdatedBeneficiary;
	}
	
	public boolean deleteBnenficiary(Long id) {
		
		Beneficiary beneficiary = beneficiaryRepo.findById(id).get();
		beneficiaryRepo.delete(beneficiary);
		
		if(beneficiaryRepo.existsById(id)) {return false;}
		else {return true;}
		
	}
}
