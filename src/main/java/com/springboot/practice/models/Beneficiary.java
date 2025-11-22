package com.springboot.practice.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Beneficiary_Table")
public class Beneficiary {
	
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true)
    private String name;
    private int age;
    private String vaccineType; // e.g., "Covaxin", "Covishield"
    private boolean vaccinated;
	public Beneficiary() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Beneficiary(Long id, String name, int age, String vaccineType, boolean vaccinated) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.vaccineType = vaccineType;
		this.vaccinated = vaccinated;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getVaccineType() {
		return vaccineType;
	}
	public void setVaccineType(String vaccineType) {
		this.vaccineType = vaccineType;
	}
	public boolean isVaccinated() {
		return vaccinated;
	}
	public void setVaccinated(boolean vaccinated) {
		this.vaccinated = vaccinated;
	}
	@Override
	public String toString() {
		return "Beneficiary [id=" + id + ", name=" + name + ", age=" + age + ", vaccineType=" + vaccineType
				+ ", vaccinated=" + vaccinated + "]";
	}
    
    
    

}
