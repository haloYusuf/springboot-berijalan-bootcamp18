package com.bootcamp18.training.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder //Untuk pemanggilan
@Data //Setter Getter
@AllArgsConstructor
@NoArgsConstructor
public class ReqLoginDto {
    private String email;
    private String password;
}
