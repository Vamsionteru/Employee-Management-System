package com.example.demo.serviceimpli;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.registration;
import com.example.demo.repository.registration_repository;
import com.example.demo.service.registration_service;

import jakarta.transaction.Transactional;

@Service
public class registration_serviceimpli implements registration_service {
	final registration_repository repo;

	registration_serviceimpli(registration_repository repo) {
		this.repo = repo;
	}
	
	@Override
	public String registration(registration r) {
		repo.save(r);
		return "Successfully Registered";
	}

	@Override
	public String registrations(List<registration> rs) {
		repo.saveAll(rs);
		return "Registrations Completed";
	}

	@Transactional
	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "id " + id + " details Successfully Deleted";
	}

	@Transactional
	@Override
	public String deletebyemail(String email) {
		repo.deleteByEmail(email);
		return "Email " + email + " details Successfully Deleted";
	}

	@Transactional
	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Mobile_Number " + mobilenumber + " details Successfully Deleted";
	}

	@Transactional
	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "Username " + username + " details Successfully Deleted";
	}

	@Override
	public Optional<registration> registrationdatabyid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public registration registrationdatabyusername(String username) {
		return repo.findByUsername(username);
	}

	@Override
	public registration registrationdatabyemail(String email) {
		return repo.findByEmail(email);
	}

	@Override
	public registration registrationdatabymobilenumber(Long mobilenumber) {
		return repo.findByMobilenumber(mobilenumber);
	}
	
	@Override
	public List<registration> getAllData() {
		return repo.findAll();
	}

	@Override
	public String updatebyid(Integer id, registration r) {
		Optional<registration> olddata = repo.findById(id);
		if (olddata.isPresent()) {
			registration existingdata = olddata.get();
			existingdata.setFirst_name(r.getFirst_name());
			existingdata.setLast_name(r.getLast_name());
			existingdata.setEmail(r.getEmail());
			existingdata.setUsername(r.getUsername());
			existingdata.setGender(r.getGender());
			existingdata.setMobile_number(r.getMobile_number());
			existingdata.setPassword(r.getPassword());
			repo.save(existingdata);
		}
		else { 
			//return id + "data not found";
			System.out.println("Data Not Found");
		}
		return "Successfully Updated";
	}
	
	@Override
	public String updatebyemail(String email, registration r) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updatebymobilenumber(Long mobilenumber, registration r) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updatebyusername(String username, registration r) {
		// TODO Auto-generated method stub
		return null;
	}

}
