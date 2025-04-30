package com.malek.mangas.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.malek.mangas.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByUsername(String username);
}