package com.bootcamp18.training.controller;

import com.bootcamp18.training.dto.request.ReqCreateuserDto;
import com.bootcamp18.training.dto.request.ReqLoginDto;
import com.bootcamp18.training.dto.response.BaseResponse;
import com.bootcamp18.training.dto.response.ResCreateUserDto;
import com.bootcamp18.training.dto.response.ResLoginDto;
import com.bootcamp18.training.service.AuthService;
import com.bootcamp18.training.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/v1/auth")
public class AuthController {
    private final AuthService authService;
    private final UserService userService;

    public AuthController(AuthService authService, UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<BaseResponse<ResLoginDto>> loginUser(@RequestBody ReqLoginDto request){
        ResLoginDto resLoginDto = authService.loginUser(request);
        BaseResponse<ResLoginDto> response = new BaseResponse<>();
        response.setMessage("Success Login User");
        response.setData(resLoginDto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<BaseResponse<ResCreateUserDto>> registerUser(@Valid @RequestBody ReqCreateuserDto reqCreateuserDto){
        ResCreateUserDto resCreateUserDto = userService.createUser(reqCreateuserDto);
        BaseResponse<ResCreateUserDto> response = new BaseResponse<>();
        response.setData(resCreateUserDto);
        return ResponseEntity.ok(response);
    }
}
