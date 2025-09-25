package com.example.Shopper.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Shopper.entity.Malladmin;
import com.example.Shopper.service.MalladminService;

@RestController
public class MalladminController {
	@Autowired
	public MalladminService maserv;
	
	//insert(POST)
	@PostMapping("/addadmin")
	public Malladmin addadmin(@RequestBody Malladmin m){
		return maserv.addadmin(m);
	}
	
	//retrieve(GET)
	@GetMapping("/getadmin")
	public List<Malladmin> getadmin() {
		return maserv.getadmin();
	}
	
	//delete(DELETE)
	@DeleteMapping("/deleteadmin/{aid}")
	public void deleteadmin(@PathVariable int aid) {
		maserv.deleteadmin(aid);
	}
	
	@PutMapping("/updateadmin")
	public ResponseEntity<?> updateIt(@RequestBody Malladmin admin) {
	    if (maserv.existsById((int) admin.getId())) 
	    {
	        Malladmin updatedItem = maserv.UpdateItem(admin);
	        return ResponseEntity.ok(updatedItem);
	    } 
	    else 
	    {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item with ID " + admin.getId() + " not found.");
	    }
	}

	
	
	
	
}
