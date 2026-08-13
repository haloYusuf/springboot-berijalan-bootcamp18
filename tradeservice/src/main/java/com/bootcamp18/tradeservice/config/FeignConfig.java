package com.bootcamp18.tradeservice.config;

import com.bootcamp18.tradeservice.exception.BadRequestException;
import com.bootcamp18.tradeservice.exception.NotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public ErrorDecoder errorDecoder() {
        return new ErrorDecoder() {
            private final ErrorDecoder defaultDecoder = new Default();

            @Override
            public Exception decode(String methodKey, Response response) {
                // Konversi error dari service lain ke custom exception milik kita
                if (response.status() == 404) {
                    return new NotFoundException("Data tidak ditemukan dari service tujuan!");
                }
                if (response.status() == 400) {
                    return new BadRequestException("Request ditolak oleh service tujuan!");
                }
                // Jika statusnya 500, biarkan default
                return defaultDecoder.decode(methodKey, response);
            }
        };
    }
}
