package com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.services;

import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto.LoginDTO;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto.SignUpDTO;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.dto.UserDTO;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.entities.User;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.exceptions.ResourceNotFoundException;
import com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        return userRepository
                .findByEmail(username)
                .orElseThrow(()-> new BadCredentialsException("User with email " + username + " not found."));
    }

    public User getUserById(Long userId){
        return userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("user with id " + userId + " not found"));
    }

    // Signup flow
    public UserDTO signUp(SignUpDTO signUpDTO) {
        Optional<User> user = userRepository.findByEmail(signUpDTO.getEmail());
        if(user.isPresent()){
            throw new BadCredentialsException("User with email already exits " + signUpDTO.getEmail());
        }

        User toBeCreatedUser = modelMapper.map(signUpDTO,User.class);
        // Password encoding here
        toBeCreatedUser.setPassword(passwordEncoder.encode(signUpDTO.getPassword()));
        User savedUser = userRepository.save(toBeCreatedUser);

        return modelMapper.map(savedUser, UserDTO.class);


    }

   }
