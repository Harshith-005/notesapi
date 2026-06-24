package com.harshith.notesapi.service;

import com.harshith.notesapi.dto.UserDto;
import com.harshith.notesapi.entity.User;
import com.harshith.notesapi.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    public UserDto createUser(UserDto userDto) {
        User user = modelMapper.map(userDto, User.class);

        User saveduser = userRepository.save(user);

        return modelMapper.map(saveduser,UserDto.class);
    }

    public UserDto getUserByid(Long id)
    {
        if(userRepository.findById(id).isPresent())
        {
            User user = userRepository.findById(id).get();
            return modelMapper.map(user,UserDto.class);
        }
        else
        {
            throw new com.harshith.notesapi.exception.ResourceNotFoundException("User with id " + id + " does not exist");
        }

    }
    public List<UserDto> getAllUsers(){
        List<User> users = userRepository.findAll();
        return users.stream().map(user -> modelMapper.map(user, UserDto.class)).toList();
    }

    public String deleteUserById(Long id)
    {
        if(userRepository.existsById(id))
        {
            userRepository.deleteById(id);
            return "User has been deleted";
        }
        else{
            return "User with id " + id + " does not exist";
        }
    }

    public UserDto updateUser(Long id, UserDto userDto) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new com.harshith.notesapi.exception.ResourceNotFoundException("User with id " + id + " does not exist"));
        modelMapper.map(userDto, existingUser);
        userRepository.save(existingUser);
        return modelMapper.map(existingUser, UserDto.class);
    }


}