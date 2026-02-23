package de.mathisneunzig.demo.controller;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.mathisneunzig.demo.dto.PetDTO;
import de.mathisneunzig.demo.entities.Pet;
import de.mathisneunzig.demo.service.PetService;

/**
 * REST controller for pet endpoints.
 */
@RestController
@RequestMapping("/pets") // GET https://localhost:8080/pets
public class PetController {
	
	@Autowired
	PetService petService;

    @GetMapping
    public ResponseEntity<List<Pet>> getAll() {
    	return new ResponseEntity<>(petService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getById(@PathVariable UUID id) {
    	try {
    		return new ResponseEntity<>(petService.getById(id), HttpStatus.OK);
    	} catch(NoSuchElementException e) {
    		return new ResponseEntity<>("Pet with ID " + id + " not found!", HttpStatus.NOT_FOUND);
    	}
    }

    @PostMapping
    public ResponseEntity<Object> create(@RequestBody PetDTO dto) {
    	return new ResponseEntity<>(petService.create(dto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteById(@PathVariable UUID id) {
    	try {
    		petService.delete(id);
    		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    	} catch(NoSuchElementException e) {
    		return new ResponseEntity<>("Pet with ID " + id + " not found!", HttpStatus.NOT_FOUND);
    	}
    }

}
