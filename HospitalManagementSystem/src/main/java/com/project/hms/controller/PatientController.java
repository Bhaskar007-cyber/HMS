package com.project.hms.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.hms.model.Patient;
import com.project.hms.service.PatientService;
@RestController
@RequestMapping("/patients")
public class PatientController {
private PatientService service;
public PatientController(PatientService service) {
	super();
	this.service = service;
}
@PostMapping
public ResponseEntity<?>savepatient(@RequestBody Patient patient){
	Patient obj = service.savepatient(patient);
	if(obj != null) {
		return new ResponseEntity<>("patient added successfully.....", HttpStatus.ACCEPTED);
	}
	else {
		return new ResponseEntity<>("error in adding patient .....", HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
@GetMapping
public ResponseEntity<?> findAllPatients() {
	List<Patient> patients = service.findAllPatients();
	if(patients.size() !=0) {
		return new ResponseEntity<>(patients, HttpStatus.FOUND);
	}
	else {
		return new ResponseEntity<>("No Data", HttpStatus.NO_CONTENT);
	}
}
@GetMapping("/{id}")
public ResponseEntity<?> findPatientById(@PathVariable int id) {
	Patient obj = service.findPatientById(id);
	if(obj.getId() !=0) {
		return new ResponseEntity<>(obj, HttpStatus.FOUND); 
	}
	else {
		return new ResponseEntity<>("Invalid Patient ID", HttpStatus.BAD_REQUEST);
	}
}

}
