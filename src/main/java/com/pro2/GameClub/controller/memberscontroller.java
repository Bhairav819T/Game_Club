package com.pro2.GameClub.controller;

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

import com.pro2.GameClub.entity.Members;
import com.pro2.GameClub.service.membersservice;

@RestController
@RequestMapping("/members")
public class memberscontroller {
	
	//members service =MS
	@Autowired
	private membersservice MS;
	
	@PostMapping("/save")
	public Members save(@RequestBody Members m) {
		return MS.saveMembers(m);
	}
	
	@GetMapping("/{id}")
	public Members findById(@PathVariable String id) {
		return MS.getMembersById(id);
	}
	
	@GetMapping("/all")
	public List<Members> findAll(){
		return MS.getMembers();
	}
	
	@PutMapping("/{id}")
	public Members updateMembers(@RequestBody Members m,@PathVariable String id) {
		return MS.updateMembers(m, id);
	}
	
	@DeleteMapping("/{id}")
	public boolean deleteMembers(@PathVariable String id) {
		return MS.deleteProduct(id);
	}
}