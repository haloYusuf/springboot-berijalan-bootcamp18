package com.bootcamp18.pokemonservice.aspect;

import com.bootcamp18.pokemonservice.dto.message.ProductViewMessage;
import com.bootcamp18.pokemonservice.dto.response.ResPokemonDto;
import com.bootcamp18.pokemonservice.producer.KafkaProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class PokemonTraackingAspect {
    private final KafkaProducer<ProductViewMessage> kafkaProducer;

    @AfterReturning(
            pointcut = "execution(* com.bootcamp18.pokemonservice.service.impl.PokemonServiceImpl.getPokemonById(..))",
            returning = "result"
    )
    public void trackPokemon(JoinPoint joinPoint, Object result) {
        if(result instanceof ResPokemonDto pokemonDto) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            ProductViewMessage message = new ProductViewMessage(
                    pokemonDto.getName(),
                    LocalDateTime.now().format(formatter)
            );

            kafkaProducer.sendMessage("POKEMON_VIEW", message);
        }
    }
}
