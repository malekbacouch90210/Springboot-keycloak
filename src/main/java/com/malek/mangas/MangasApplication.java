package com.malek.mangas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.malek.mangas.entities.Manga;
import com.malek.mangas.entities.Role;
import com.malek.mangas.entities.User;
import com.malek.mangas.service.UserService;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class MangasApplication implements CommandLineRunner {

    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;
    
    @Autowired
    PasswordEncoder passwordEncoder;
    
    UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(MangasApplication.class, args);
        
    }
    
	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}

	/*@PostConstruct
	void init_users() {
		// ajouter les rôles
		userService.addRole(new Role(null, "ADMIN"));
		userService.addRole(new Role(null, "AGENT"));
		userService.addRole(new Role(null, "USER"));
		// ajouter les users
		userService.saveUser(new User(null, "admin", "123", true, null));
		userService.saveUser(new User(null, "malek", "123", true, null));
		userService.saveUser(new User(null, "user1", "123", true, null));
		// ajouter les rôles aux users
		userService.addRoleToUser("admin", "ADMIN");
		userService.addRoleToUser("malek", "USER");
		userService.addRoleToUser("malek", "AGENT");
		userService.addRoleToUser("user1", "USER");
	}*/
    
    
    
    @Override
    public void run(String... args) throws Exception {
////        // Expose les ids des entités Manga pour les réponses API
//    	System.out.println("Password Encoded BCRYPT :******************** ");
//    	System.out.println(passwordEncoder.encode("123"));
        repositoryRestConfiguration.exposeIdsFor(Manga.class);
    }
}
