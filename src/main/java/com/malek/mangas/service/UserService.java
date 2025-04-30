package com.malek.mangas.service;

import com.malek.mangas.entities.Role;
import com.malek.mangas.entities.User;

public interface UserService {
	void deleteAllusers();
	void deleteAllRoles(); User saveUser(User user);
	User findUserByUsername (String username);
	Role addRole(Role role);
	User addRoleToUser(String username, String rolename);

}
