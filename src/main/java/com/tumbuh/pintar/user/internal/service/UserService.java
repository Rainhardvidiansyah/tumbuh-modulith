package com.tumbuh.pintar.user.internal.service;


import com.tumbuh.pintar.user.api.dto.request.CreateUserRequestDto;
import com.tumbuh.pintar.user.api.events.UserCreatedEvent;
import com.tumbuh.pintar.user.internal.data.UserEmailInfo;
import com.tumbuh.pintar.user.internal.data.UserInfo;
import com.tumbuh.pintar.user.internal.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);

    private final ApplicationEventPublisher eventPublisher;

    private final UserRepository userRepository;

    public UserService(
            ApplicationEventPublisher eventPublisher,
            UserRepository userRepository) {
        this.eventPublisher = eventPublisher;
        this.userRepository = userRepository;
    }


    public void saveUser(CreateUserRequestDto userRequestDto){

        if(userRequestDto == null){
            throw new RuntimeException("User Dto Cannot be null");
        }

        if(userRepository.getUserByEmail(userRequestDto.getEmail()).isPresent()){
            throw new RuntimeException("This email cannot be used to register");
        }

        LOGGER.info("Save user method is hit");
        this.userRepository.saveUser(userRequestDto.getEmail(), userRequestDto.getPassword());
    }



    public UserInfo getUserById(Long id){
        LOGGER.info("Get User By Id is hit");
        UserInfo userInfo = this.userRepository.getUsersById(id);
        eventPublisher.publishEvent(new UserCreatedEvent(userInfo.getEmail()));
        return userInfo;
    }


    private UserEmailInfo getUserByEmail(String email){
        if(email.isEmpty()){
            throw new RuntimeException("Email is empty. Please fill the email");
        }
        return this.userRepository.getUserByEmail(email).get();
    }





}
