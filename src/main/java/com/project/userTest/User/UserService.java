package com.project.userTest.User;

import com.project.userTest.User.dto.UserMapper;
import com.project.userTest.User.dto.UserRequest;
import com.project.userTest.User.dto.UserResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // CREATE USER
    public UserResponse createUser(UserRequest dto) {
        User user = UserMapper.toEntity(dto);
        User savedUser = userRepository.save(user);
        return UserMapper.toResponse(savedUser);
    }

    // GET USER BY ID
    public UserResponse getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));
        return UserMapper.toResponse(user);
    }

    // GET ALL USERS - COMPLETO
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(UserMapper::toResponse)
                .collect(Collectors.toList());
    }

    // DELETE USER
    public void deleteById(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado com ID: " + id);
        }
        userRepository.deleteById(id);
    }

    public UserResponse updateUserById(UUID id, UserRequest dto) {
        // Busca o usuário existente
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + id));

        // Atualiza apenas os campos permitidos
        existingUser.setUser_name(dto.getUser_name());
        existingUser.setUser_email(dto.getUser_email());
        existingUser.setUpdateAc(LocalDateTime.now()); // Atualiza a data

        // Salva as alterações
        User updatedUser = userRepository.save(existingUser);

        // Retorna o response
        return UserMapper.toResponse(updatedUser);
    }
}