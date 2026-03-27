package com.souhancir_voitures.service;

import com.souhancir_voitures.dto.VoitureDTO;
import com.souhancir_voitures.entities.Role;
import com.souhancir_voitures.entities.User;
import com.souhancir_voitures.entities.Voiture;

public interface UserService {
	
	void deleteAllusers();
	void deleteAllRoles();
	User saveUser(User user);
	
	User findUserByUsername (String username);
	Role addRole(Role role);
	User addRoleToUser(String username, String rolename);
	VoitureDTO convertEntityToDto(Voiture vo);

}
