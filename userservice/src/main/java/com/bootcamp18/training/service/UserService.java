package com.bootcamp18.training.service;

import com.bootcamp18.training.dto.request.ReqCreateuserDto;
import com.bootcamp18.training.dto.response.ResCreateUserDto;
import com.bootcamp18.training.dto.response.ResDetailUserDto;

public interface UserService {
    ResCreateUserDto createUser(ReqCreateuserDto reqCreateuserDto);
    ResDetailUserDto getDetailUser(Long currentId, Long id);
    Boolean checkAvailUserId(Long id);
}
