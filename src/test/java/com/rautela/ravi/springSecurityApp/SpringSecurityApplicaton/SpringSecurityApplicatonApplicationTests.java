package com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton;

import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.entities.User;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringSecurityApplicationApplicationTests {

	@Autowired
	private JwtService jwtService;

	@Test
	void contextLoads() {

		User user = new User(4L, "rautela@gmail.com","12345");

		String token = jwtService.generateToken(user);
		System.out.println(token);

		Long id = jwtService.getUserIdFromToken(token);
		System.out.println(id);
	}

}
