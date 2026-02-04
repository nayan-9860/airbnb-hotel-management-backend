package com.coding.airBnbApp.security;

import com.coding.airBnbApp.Dto.LoginDto;
import com.coding.airBnbApp.Dto.SignUpRequestDto;
import com.coding.airBnbApp.Dto.UserDto;
import com.coding.airBnbApp.Entity.Enums.Role;
import com.coding.airBnbApp.Entity.User;
import com.coding.airBnbApp.Exception.ResourceNotFoundException;
import com.coding.airBnbApp.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final jwtService jwtService;

    public UserDto signUp(SignUpRequestDto signUpRequestDto){

        User user  = userRepository.findByEmail(signUpRequestDto.getEmail())
                .orElse(null);

        if(user != null ){
            throw new RuntimeException("user is already present with same email id ");
        }

        User newUser = modelMapper.map(signUpRequestDto , User.class);
        newUser.setRoles(Set.of(Role.GUEST));
        newUser.setPassword(passwordEncoder.encode(signUpRequestDto.getPassword()));

        newUser = userRepository.save(newUser);

        return modelMapper.map(newUser , UserDto.class);
    }


    public String[] login(LoginDto loginDto){

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginDto.getEmail() , loginDto.getPassword()
        ));

        User user = (User)authentication.getPrincipal();

        String [] arr = new String[2];
        arr[0] = jwtService.generateAccessToken(user);
        arr[1] = jwtService.generateRefreshToken(user);

        return arr;
    }

    public String refreshToken(String refreshToken){
        Long id = jwtService.getUserIdFromToken(refreshToken);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user was not found with id"));

        return jwtService.generateRefreshToken(user);
    }
}
