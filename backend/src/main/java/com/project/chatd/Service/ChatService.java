package com.project.chatd.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.chatd.Entity.Chat;
import com.project.chatd.Repository.ChatRepository;

@Service
@Transactional
public class ChatService {
	
	private final ChatRepository chatRepository;
	
	public ChatService(ChatRepository chatRepository) {
		this.chatRepository = chatRepository;
	}
	
	public Chat getChatById(String id) {
		return chatRepository.findById(id)
				.orElseThrow();
	}
	
	public Chat getChatByName(String name) {
		return chatRepository.findByName(name);
	}
	
	public List<Chat> getAllGroupChats() {
		
		List<Chat> chatGroups = new ArrayList<>();
		
		for (Chat chat : chatRepository.findAll()) {
			
			if(chat.getType().equalsIgnoreCase("GROUP")) {
				chatGroups.add(chat);
			}
		}
		
		return chatGroups;
	}
	
	public List<Chat> getAllDirectChats(){
		
		List<Chat> chatDirects = new ArrayList<>();
		
		for (Chat chat : chatRepository.findAll()) {
			
			if(chat.getType().equalsIgnoreCase("DIRECT")) {
				chatDirects.add(chat);
			}
		}
		
		return chatDirects;
	}
	
}
