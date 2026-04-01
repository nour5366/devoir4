package com.nour.series;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.nour.series.entites.Role;
import com.nour.series.entites.User;
import com.nour.series.service.SeriesService;
import com.nour.series.service.UserService;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class SeriesApplication implements CommandLineRunner {

	@Autowired
	SeriesService seriesService;

	@Autowired
	UserService userService;

	public static void main(String[] args) {
		SpringApplication.run(SeriesApplication.class, args);
	}

	@Autowired
	org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Password Encoded BCRYPT :******************** ");
		System.out.println(passwordEncoder.encode("123"));
		
		/*
		 * seriesService.saveSeries(new Series("Breaking Bad", 62L, new Date()));
		 * seriesService.saveSeries(new Series("The Wire", 60L, new Date()));
		 * seriesService.saveSeries(new Series("Game of Thrones", 73L, new Date()));
		 */
	}

	@PostConstruct
	void init_users() {
		// ajouter les rôles
		userService.addRole(new Role(null, "ADMIN"));
		userService.addRole(new Role(null, "AGENT"));
		userService.addRole(new Role(null, "USER"));

		// ajouter les users
		userService.saveUser(new User(null, "admin", "123", true, null));
		userService.saveUser(new User(null, "nour", "123", true, null));
		userService.saveUser(new User(null, "user1", "123", true, null));

		// ajouter les rôles aux users
		userService.addRoleToUser("admin", "ADMIN");
		userService.addRoleToUser("nour", "USER");
		userService.addRoleToUser("nour", "AGENT");
		userService.addRoleToUser("user1", "USER");
	}
}
