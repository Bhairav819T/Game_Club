package com.pro2.GameClub.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection="game_club")
public class Members {
	@Id
	private String member_id;
	private String name;
	private double balance;
	private String phone;
	
	
	
	public Members() {}
	
	public Members(String name, double balance, String phone) {
		super();
		this.name = name;
		this.balance = balance;
		this.phone = phone;
	}
	
	public String getMember_id() {
		return member_id;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	

}
