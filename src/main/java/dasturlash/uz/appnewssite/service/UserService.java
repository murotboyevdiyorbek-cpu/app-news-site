package dasturlash.uz.appnewssite.service;

import dasturlash.uz.appnewssite.dto.ApiResponse;
import dasturlash.uz.appnewssite.dto.UserDTO;
import dasturlash.uz.appnewssite.entity.UserEntity;
import dasturlash.uz.appnewssite.exception.type.ResourceNotFountException;
import dasturlash.uz.appnewssite.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserDTO(
                        user.getId(),
                        user.getFullName(),
                        user.getUsername(),
                        user.getRole().getName())).toList();
    }

    public UserDTO getUserById(Long id){
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFountException("User not found id: " + id));

        return new UserDTO(
                user.getId(),
                user.getFullName(),
                user.getUsername(),
                user.getRole().getName());
    }

    public ApiResponse deleteUser(Long id){

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFountException("User not found id: " + id));
        userRepository.delete(user);
        return new ApiResponse("User deleted", true);
    }

    public ApiResponse updateUser(Long id, UserDTO userDTO){
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFountException("User not found id: " + id));
        user.setFullName(userDTO.fullName());
        user.setUsername(userDTO.username());
        userRepository.save(user);
        return new ApiResponse("User updated", true);
    }
}

