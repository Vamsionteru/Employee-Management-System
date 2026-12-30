package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.registration;
import com.example.demo.service.registration_service;

@Controller
@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class registration_controller {	
	final registration_service service;

	registration_controller(registration_service service) {
		this.service = service;
	}
	
	@PostMapping("/registration")
	public String registration(@RequestBody registration r) {
		return service.registration(r);
	}
	
	@PostMapping("/registrations")
	public String registrations(@RequestBody List<registration> rs) {
		return service.registrations(rs);
	}
	
	@DeleteMapping("/deleteregisterid/{id}")
	public String deletebyid(@PathVariable Integer id) {
		return service.deletebyid(id);
	}
	
	@DeleteMapping("/deleteregisteremail/{email}")
	public String deletebyemail(@PathVariable String email) {
		return service.deletebyemail(email);
	}
	
	@DeleteMapping("/deleteregistermobilenumber/{mobilenumber}")
	public String deletebymobilenumber(@PathVariable Long mobilenumber) {
		return service.deletebymobilenumber(mobilenumber);
	}
	
	@DeleteMapping("/deleteregisterusername/{username}")
	public String deletebyusername(@PathVariable String username) {
		return service.deletebyusername(username);
	}
	
	@GetMapping("/getregisterid/{id}")
	public Optional<registration> registrationdatabyid(@PathVariable Integer id) {
		return service.registrationdatabyid(id);
	}
	
	@GetMapping("/getregisterusername/{username}")
	public registration registrationdatabyusername(@PathVariable String username) {
		return service.registrationdatabyusername(username);
	}
	
	@GetMapping("/getregisteremail/{email}")
	public registration registrationdatabyemail(@PathVariable String email) {
		return service.registrationdatabyemail(email);
	}
	
	@GetMapping("/getregistermobilenumber/{mobilenumber}")
	public registration registrationdatabymobilenumber(@PathVariable Long mobilenumber) {
		return service.registrationdatabymobilenumber(mobilenumber);
	}
	
	@GetMapping("/getregistersdata")
	public List<registration> getAllData() {
		return service.getAllData();
	}
	
	@PutMapping("/updateregisteredid/{id}")
	public String updatebyid(@PathVariable Integer id, @RequestBody registration r) {
		return service.updatebyid(id, r);
	}
	
	@PutMapping("/updateregisteredemail/{email}")
	public String updatebyemail(@PathVariable String email, @RequestBody registration r) {
		return service.updatebyemail(email, r);
	}
	
	@PutMapping("/updateregisteredmobilenumber/{mobilenumber}")
	public String updatebymobilenumber(@PathVariable Long mobilenumber, @RequestBody registration r) {
		return service.updatebymobilenumber(mobilenumber, r);
	}
	
	@PutMapping("/updateregisteredusername/{username}")
	public String updatebyusername(@PathVariable String username, @RequestBody registration r) {
		return service.updatebyusername(username, r);
	}
	
}
