package com.bootcamp18.tradeservice.rest;

import com.bootcamp18.tradeservice.dto.response.BaseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "userservice")
public interface UserServiceClient {
    @GetMapping("/user/rest/v1/user/exist/{id}")
    BaseResponse<Boolean> checkExistUser(@PathVariable Long id);
}
