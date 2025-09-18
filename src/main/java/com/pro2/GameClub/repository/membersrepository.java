package com.pro2.GameClub.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.pro2.GameClub.entity.Members;

public interface membersrepository extends MongoRepository<Members,String>{

}
