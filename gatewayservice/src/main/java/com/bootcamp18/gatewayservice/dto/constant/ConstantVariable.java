package com.bootcamp18.gatewayservice.dto.constant;

import java.util.List;

public class ConstantVariable {
    public static final List<String> PUBLIC_ENDPOINT = List.of(
            "/gateway/user/rest/v1/auth/login",
            "/gateway/user/rest/v1/auth/register"
    );
}
