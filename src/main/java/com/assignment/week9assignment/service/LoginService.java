package com.assignment.week9assignment.service;

import com.assignment.week9assignment.dto.LoginDto;
import com.assignment.week9assignment.entity.User;
import com.assignment.week9assignment.repository.UserRepository;
import com.assignment.week9assignment.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    private final UserRepository userRepository;

    public String login(LoginDto loginDto) {

        User user = userRepository.findByUsername(loginDto.username()).get();
        if(user == null) throw  new RuntimeException("Invalid credentials");
        if(!passwordEncoder.matches(loginDto.password(), user.getPassword())){
            throw  new RuntimeException( "Invalid credentials");
        }

        return jwtUtil.generateToken(user);










//        Authentication authentication=authenticationManager
//        .authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword()));
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//        String jwt= utills.generateJwtToken(authentication);
//        return ResponseEntity.ok(jwt);

    }
}
