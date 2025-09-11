package com.santiago.task_board.services;

import com.santiago.task_board.dtos.RoleDto;
import com.santiago.task_board.dtos.UserRequestDto;
import com.santiago.task_board.dtos.UserResponseDto;
import com.santiago.task_board.repositories.UserRepository;
import com.santiago.task_board.schemas.Role;
import com.santiago.task_board.schemas.User;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(Integer id) {
        return userRepository.findById(id).get();
    }

    @Override
    public void deleteById(Integer id) {
        userRepository.deleteById(id);
    }

    @Override
    public UserResponseDto createUser(UserRequestDto usuarioRequest){
        User newUser = modelMapper.map(usuarioRequest, User.class);
        return modelMapper.map(newUser, UserResponseDto.class);
    };

    @Override
    public List<UserResponseDto> findAllUsers(){
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(user -> modelMapper.map(user, UserResponseDto.class))
                .collect(Collectors.toList());
    };

    @Override
    public UserResponseDto findUserById(Integer id) {
        User user = userRepository.findByIdWithRoles(id).orElseThrow(() -> new RuntimeException("No existe el usuario."));
        // copiar la colección antes de mapear (evita ConcurrentModificationException)
        Set<Role> roles = new HashSet<>(user.getRoles());

        // mapear el user a UserDTO
        UserResponseDto dto = modelMapper.map(user, UserResponseDto.class);

        // mapear los roles a RoleDTO y setearlos
        dto.setRoles(
                roles.stream()
                        .map(r -> modelMapper.map(r, RoleDto.class))
                        .collect(Collectors.toList())
        );

        return dto;
    }

    @Override
    public UserResponseDto updateUserById(UserRequestDto userRequestDto, Integer idUser) {
        User userDb = findById(idUser);
        userDb.setUserName(userRequestDto.getUserName());
        if (userRequestDto.getUserName() == null || userRequestDto.getUserName().isEmpty()) {
            throw new IllegalArgumentException("El nombre del usuario no puede estar vacío.");
        }
        User updatedUser = userRepository.save(userDb);
        return modelMapper.map(updatedUser, UserResponseDto.class);
    }
}
