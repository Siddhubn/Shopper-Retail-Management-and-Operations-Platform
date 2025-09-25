package com.example.Shopper.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Shopper.entity.Malladmin;
import com.example.Shopper.repository.MalladminRepo;

@Service
public class MalladminService {
	@Autowired
	public MalladminRepo marepo;
	
	//inserting data
	public Malladmin addadmin(Malladmin ma) {
		return marepo.save(ma);
	}
	
	//getting the data from database
	public List<Malladmin> getadmin(){
		return marepo.findAll();
	}
	
	//deleting the data from database
	public void deleteadmin(int eid) {
		marepo.deleteById(eid);
	}
	
	public Malladmin UpdateItem(Malladmin admin) {
		long itemid = admin.getId();
		Malladmin item1 = marepo.findById((int) itemid).get();
		item1.setId(admin.getId());
		return marepo.save(admin);
	}

	public boolean existsById(Integer id) {
		return marepo.existsById(id);
	}
		
	
}
