package com.malek.mangas.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.malek.mangas.entities.Role;


public interface RoleRepository extends JpaRepository<Role, Long> {
	Role findByRole(String role);
}
