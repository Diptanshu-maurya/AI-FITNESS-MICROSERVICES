package com.fitness.UserService.service;

import com.fitness.UserService.dto.RegisterRequest;
import com.fitness.UserService.dto.UserResponse;
import com.fitness.UserService.models.User;
import com.fitness.UserService.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse register(RegisterRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            User existUser=userRepository.findByEmail(request.getEmail());
            UserResponse userResponse=new UserResponse();
            userResponse.setId(existUser.getId());
            userResponse.setFirstName(existUser.getFirstName());
            userResponse.setKeycloakId(request.getKeycloakId());
            userResponse.setEmail(existUser.getEmail());
            userResponse.setLastName(existUser.getLastName());
            userResponse.setCreatedAt(existUser.getCreatedAt());

          //  throw new RuntimeException("User already exits");
        }
        User user=new User();
        user.setEmail(request.getEmail());
        user.setKeycloakId(request.getKeycloakId());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPassword(request.getPassword());

        User saveUser=userRepository.save(user);
        UserResponse userResponse=new UserResponse();
        userResponse.setId(saveUser.getId());
        userResponse.setFirstName(saveUser.getFirstName());
        userResponse.setEmail(saveUser.getEmail());
        userResponse.setKeycloakId(saveUser.getKeycloakId());
        userResponse.setLastName(saveUser.getLastName());
        userResponse.setCreatedAt(saveUser.getCreatedAt());


        return userResponse;





    }
    public UserResponse getUserById(String userId){

        User user=userRepository.findById(userId).orElseThrow
                ( ()->new RuntimeException("user does not exists") );
        UserResponse userResponse=new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setCreatedAt(user.getCreatedAt());
        return userResponse;
    }
    public Boolean existsByUserId(String userId){
        Boolean flag=userRepository.existsById(userId);
        System.out.println("isexist"+flag);

        return flag;
    }
}
