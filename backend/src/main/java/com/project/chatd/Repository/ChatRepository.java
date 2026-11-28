package com.project.chatd.Repository;


import org.springframework.data.mongodb.repository.MongoRepository;

import com.project.chatd.Entity.Chat;

public interface ChatRepository extends MongoRepository<Chat, String>{
	
	Chat findByName(String name);
}
