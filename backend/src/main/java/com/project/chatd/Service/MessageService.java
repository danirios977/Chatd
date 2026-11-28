package com.project.chatd.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.project.chatd.Entity.Message;
import com.project.chatd.Repository.MessageRepository;

@Service
public class MessageService {

	private final MessageRepository messageRepository;
	
	public MessageService(MessageRepository messageRepository) {
		this.messageRepository = messageRepository;
	}
	
	public Message getMessageById(String id) {
		return messageRepository.findById(id).orElseThrow();
	}
	
	public List<Message> getMessagesByContent(String content) {
		List<Message> messageFinded = new ArrayList<>();
		
		for (Message message : messageRepository.findAll()) {
			
			if(message.getContent().equalsIgnoreCase(content)) {
				messageFinded.add(message);
			}
		}
		
		return messageFinded;
	}
}
