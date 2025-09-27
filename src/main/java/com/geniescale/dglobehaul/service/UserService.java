package com.geniescale.dglobehaul.service;

import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.UserDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.UserMapper;
import com.geniescale.dglobehaul.mapper.UserMapper;
import com.geniescale.dglobehaul.model.User;
import com.geniescale.dglobehaul.model.User;
import com.geniescale.dglobehaul.repository.UserRepository;
import com.geniescale.dglobehaul.repository.UserRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

   public UserService(UserRepository userRepository, UserMapper userMapper) {
       this.userMapper = userMapper;
       this.userRepository = userRepository;
   }
    public User IgnoreCaseByUsername(String username) {
        return userRepository.findByUsernameIgnoreCase(username).get();

    }

    public UserDTO save(UserDTO userDTO) {
        User user = userRepository.save(userMapper.toEntity(userDTO));
        return userMapper.toDto(user);
    }

    public UserDTO findById(Integer id) {
        Optional<User> user = userRepository.findById(id);
        if (!user.isPresent()) {
            throw new EntityNotFoundException("User not found");
        }
        return userMapper.toDto(user.get());
    }

    public UserDTO update(UserDTO userDTO) {
        Optional<User> user = userRepository.findById(userDTO.getId());
        if (!user.isPresent()) {
            throw new EntityNotFoundException("User not found");
        }
        User userToUpdate = userMapper.toEntity(userDTO);
        return userMapper.toDto(userRepository.save(userToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<User> user = userRepository.findById(id);
        if (!user.isPresent()) {
            throw new EntityNotFoundException("User not found");
        }
        userRepository.delete(user.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<UserDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<User> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<User> page = userRepository.findAll(spec, pageable);
        return page.map(userMapper::toDto);
    }

    public List<UserDTO> findAll() {
        return userMapper.toDtos(userRepository.findAll());
    }
    
}
