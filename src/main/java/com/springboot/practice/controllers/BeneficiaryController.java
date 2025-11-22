package com.springboot.practice.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.practice.models.Beneficiary;
import com.springboot.practice.services.BeneficiaryService;

@RestController
@RequestMapping("/beneficiary/")
public class BeneficiaryController {

	@Autowired
	public BeneficiaryService beneficiaryService;
	
	@PostMapping("addBeneficiary")
	public Beneficiary saveBeneficiary(@RequestBody Beneficiary beneficiary) {
		return beneficiaryService.saveBeneficiary(beneficiary);
	}
	
	@GetMapping("{id}")
	public Beneficiary getBeneficiary(@PathVariable Long id) {
		return beneficiaryService.getBeneficiary(id);
	}
	
	@GetMapping("allBeneficiaries")
	public List<Beneficiary> getAllBeneficiaries(){
		return beneficiaryService.getAllBeneficiaries();
	}
	
	@PutMapping("updateBeneficiary/{id}")
	public Beneficiary updateBeneficiary(@PathVariable Long id,@RequestBody Beneficiary beneficiary) {
		return beneficiaryService.updateBeneficiary(id, beneficiary);
	}
	
	@DeleteMapping("{id}")
	public String deleteBeneficiary(@PathVariable Long id) {
		if(beneficiaryService.deleteBnenficiary(id)) {return "Dleted";}
		else {return "Not Deleted";}
	}
}
