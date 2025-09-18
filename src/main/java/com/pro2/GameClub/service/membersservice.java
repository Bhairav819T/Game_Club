package com.pro2.GameClub.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro2.GameClub.entity.Members;
import com.pro2.GameClub.repository.membersrepository;

@Service
public class membersservice {
	
	@Autowired
	private membersrepository MR;
	
	
	//Member=m;
	//membersrepository=MR;
	
	//save
	public Members saveMembers(Members m) {
		m.setMember_id(null);
		return MR.save(m);
	}
	
	//getId
	public Members getMembersById(String id) {
		return MR.findById(id).get();
		}
	
	public List<Members> getMembers(){
		return MR.findAll();
	}
	
	public boolean deleteProduct(String id) {
		Optional<Members> m=MR.findById(id);
		if(m.isEmpty()) {
			return false;
		}
		MR.deleteById(id);
		return true;
	}
	
	public Members updateMembers(Members m, String id) {
		Members existingMembers=MR.findById(id).get();
		existingMembers.setName(m.getName());
		existingMembers.setBalance(m.getBalance());
		existingMembers.setPhone(m.getPhone());
		return MR.save(existingMembers);
		
	}
}