package com.project.chatd.Service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.chatd.Entity.User;
import com.project.chatd.Repository.UserRepository;

@Service
@Transactional
public class UserService {
	
	private final UserRepository userRepository;
	
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	
	public User createUser(String userName, String email, String password, String avatarUrl) {
		
		if(userRepository.existsByEmail(email)) {
			System.out.println("Ya existe un usuario con este email");
		}
		
		User user = new User();
		user.setUserName(userName);
		user.setEmail(email);
		user.setPassword(password);
		user.setAvatarUrl(avatarUrl);
		
		User savedUser = userRepository.save(user);
		
		return savedUser;
	}
	
	public User getUserById(String id) {
		return userRepository.findById(id)
				.orElseThrow();
	}
	
	public void deactiveUser(String id) {
		User user = getUserById(id);
		user.setLastSeen(LocalDateTime.now());
		userRepository.save(user);
	}
	
}
