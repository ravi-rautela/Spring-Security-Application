package com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.controllers;


import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto.LoginDTO;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto.SignUpDTO;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto.UserDTO;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.services.AuthService;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.services.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signup(@RequestBody SignUpDTO signUpDTO){
        UserDTO userDTO = userService.signUp(signUpDTO);
        return ResponseEntity.ok(userDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO loginDTO, HttpServletResponse response){
        String token = authService.login(loginDTO);

        Cookie cookie = new Cookie("token", token);
        cookie.setHttpOnly(true);
        response.addCookie(cookie);


        return ResponseEntity.ok(token);
    }
}
