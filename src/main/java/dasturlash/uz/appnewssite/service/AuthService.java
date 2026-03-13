package dasturlash.uz.appnewssite.service;

import dasturlash.uz.appnewssite.dto.ApiResponse;
import dasturlash.uz.appnewssite.dto.LoginDTO;
import dasturlash.uz.appnewssite.dto.RegisterDTO;
import dasturlash.uz.appnewssite.entity.RoleEntity;
import dasturlash.uz.appnewssite.entity.UserEntity;
import dasturlash.uz.appnewssite.exception.type.ResourceNotFountException;
import dasturlash.uz.appnewssite.repository.RoleRepository;
import dasturlash.uz.appnewssite.repository.UserRepository;
import dasturlash.uz.appnewssite.util.AppConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public ApiResponse registerUser(@Valid RegisterDTO registerDto) {

        if(!registerDto.password().equals(registerDto.prePassword())){
            return new ApiResponse("Passwords do not match",false);
        }

        if (userRepository.existsByUsername(registerDto.username())){
            return new ApiResponse("This username already registered.",false);
        }
        RoleEntity role = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new ResourceNotFountException("Role not found"));

        UserEntity userEntity = new UserEntity(
                registerDto.fullName(),
                registerDto.username(),
                passwordEncoder.encode(registerDto.password()),
                role,
                true
        );

        userRepository.save(userEntity);

        String token = jwtService.generateToken(
                userEntity.getUsername(),
                Set.of(userEntity.getRole())
        );

        return new ApiResponse("Sucses",true,token);
    }

    public ApiResponse login(LoginDTO loginDto) {

        UserEntity user = userRepository.findByUsername(loginDto.username())
                .orElseThrow(() -> new ResourceNotFountException("User not found"));

        if (!passwordEncoder.matches(loginDto.password(), user.getPassword())) {
            return new ApiResponse("Username or password incorrect", false);
        }

        String token = jwtService.generateToken(
                user.getUsername(),
                Set.of(user.getRole())
        );

        return new ApiResponse("Success", true, token);
    }
}

