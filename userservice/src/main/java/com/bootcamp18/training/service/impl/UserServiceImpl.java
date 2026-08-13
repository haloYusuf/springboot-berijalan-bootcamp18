package com.bootcamp18.training.service.impl;

import com.bootcamp18.training.dto.request.ReqCreateuserDto;
import com.bootcamp18.training.dto.response.ResCreateUserDto;
import com.bootcamp18.training.dto.response.ResDetailUserDto;
import com.bootcamp18.training.entity.UserEntity;
import com.bootcamp18.training.exception.BadRequestException;
import com.bootcamp18.training.exception.NotFoundException;
import com.bootcamp18.training.repository.UserRepository;
import com.bootcamp18.training.service.UserService;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public ResCreateUserDto createUser(ReqCreateuserDto reqCreateuserDto) {

        if(userRepository.existsByEmail(reqCreateuserDto.getEmail())){
            throw  new BadRequestException("Email Sudah Terdaftar");
        }

        UserEntity user = new UserEntity();
        user.setEmail(reqCreateuserDto.getEmail());
        user.setFirstName(reqCreateuserDto.getFirstName());
        user.setLastName(reqCreateuserDto.getLastName());
        user.setPhoneNumber(reqCreateuserDto.getPhoneNumber());
        user.setPassword(reqCreateuserDto.getPassword());

        UserEntity result = userRepository.save(user);

        return ResCreateUserDto.builder()
                .fullName(result.getFirstName() + " " + user.getLastName())
                .build();
    }

    @Override
    public ResDetailUserDto getDetailUser(Long currentId, Long id) {
        if(!Objects.equals(currentId, id)){
            throw new NotFoundException("Gaboleh");
        }
        Optional<UserEntity> userOpt = userRepository.findById(id);

        if(userOpt.isEmpty()){
            throw new NotFoundException("ID Tidak ditemukan");
        }

        UserEntity userEntity = userOpt.get();

        return new ResDetailUserDto(userEntity.getFirstName() + " " + userEntity.getLastName(), userEntity.getPhoneNumber());
    }

    @Override
    public Boolean checkAvailUserId(Long id) {
        return userRepository.existsById(id);
    }
}
