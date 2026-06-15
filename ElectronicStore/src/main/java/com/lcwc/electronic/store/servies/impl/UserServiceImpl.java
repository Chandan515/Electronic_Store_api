package com.lcwc.electronic.store.servies.impl;

import com.lcwc.electronic.store.dtos.PageableResponse;
import com.lcwc.electronic.store.dtos.UserDto;
//import com.lcwd.electronic.store.entities.Role;
import com.lcwc.electronic.store.entities.User;
import com.lcwc.electronic.store.execeptions.ResourceNotFoundException;
import com.lcwc.electronic.store.helper.Helper;
//import com.lcwd.electronic.store.repositories.RoleRespository;
import com.lcwc.electronic.store.repositories.UserRepository;
import com.lcwc.electronic.store.servies.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper mapper;

//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private RoleRespository roleRespository;

    @Override
    public UserDto createUser(UserDto userDto) {
        // generate unique id in string format
        String userId =UUID.randomUUID().toString();
        userDto.setUserId(userId);


        //dto-.ko convart kar rha hai entity ke andar
        User user = dtoToEntity(userDto);
        //password encode kar diya
       // user.setPassword(passwordEncoder.encode(user.getPassword()));

//        //get the normal role
//        Role role = new Role();
//        role.setRoleId(UUID.randomUUID().toString());
//        role.setName("ROLE_NORMAL");
//        Role roleNormal = roleRespository.findByName("ROLE_NORMAL").orElse(role);


//user.setRoles(Arrays.asList());
        //entity ko convart kar rha hai dto ke ander
        User savedUser = userRepository.save(user);
        //entity --> dto
        UserDto newDto = entityToDto(savedUser);
        return userDto;
    }

    @Override
    public UserDto updateUser(UserDto userDto, String userId) {
        User user =userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found with given id"));
        user.setName(userDto.getName());
        //email Update
        user.setAbout(userDto.getAbout());
        user.setGender(userDto.getGender());
        user.setPassword(userDto.getPassword());
        user.setImageName(userDto.getImageName());

        // assigin normal role to user
        // by detail jo bhi api se user banega usko hum normal user banayege

        //save data
        User updateduser =userRepository.save(user);
        UserDto updatedDto =entityToDto(updateduser);

        return updatedDto;
    }

    @Override
    public void deleteUser(String userId) {
        User user =userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found with given id"));
// delete user
        userRepository.delete(user);

    }

    @Override
    public PageableResponse<UserDto> getAllUser(int pageNumber, int pageSize, String sortBy,String sortDir) {

        //pageNumber default start from 0
        //Sort sort = Sort.by(sortBy)
        Sort sort = (sortDir.equalsIgnoreCase("dese")) ? (Sort.by(sortBy).descending()) : (Sort.by(sortBy).ascending()) ;
        Pageable pageable= PageRequest.of(pageNumber, pageSize,sort);

        Page<User> page= userRepository.findAll(pageable);
        PageableResponse<UserDto> response = Helper.getPageableResponse(page, UserDto.class);
        return response;
    }

    @Override
    public UserDto getUserById(String userId) {
        User user =userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("user nat found with given id"));

        return entityToDto(user);
    }

    @Override
    public UserDto getUserByEmail(String email) {
       User user =userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found with given email id and password !!"));
      return entityToDto(user);
    }

    @Override
    public List<UserDto> searchUser(String keyword) {

       List<User> users = userRepository.findByNameContaining(keyword);
        List<UserDto> dtoList =users.stream().map(user -> entityToDto(user)).collect(Collectors.toList());
        return dtoList;
    }


    private UserDto entityToDto(User savedUser) {
//        UserDto userDto = UserDto.builder()
//                .userId(savedUser.getUserId())
//                .name(savedUser.getName())
//                .email(savedUser.getEmail())
//                .password(savedUser.getPassword())
//                .about(savedUser.getAbout())
//                .imageName(savedUser.getImageName()).build();

        return mapper.map(savedUser,UserDto.class);

    }

    private User dtoToEntity(UserDto userDto){

//        User user = User.builder()
//                .userId(userDto.getUserId())
//                .name(userDto.getName())
//                .email(userDto.getEmail())
//                .password(userDto.getPassword())
//                .about(userDto.getAbout())
//                .gender(userDto.getGender())
//                .imageName(userDto.getImageName())
//                .build();
        return mapper.map(userDto,User.class);
          }
}



