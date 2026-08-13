package com.bootcamp18.pokemonservice.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducer<T> {
    private final KafkaTemplate<String, T> kafkaTemplate;

    public void sendMessage(String topic, T message) {
        log.info("Sending topic: {}");

        kafkaTemplate.send(topic, message)
                .whenComplete((stringTSendResult, throwable) -> {
                    if(throwable != null) {
                        log.error("Kafka failed send", throwable);
                    }else{
                        log.info("Kafka sucess", stringTSendResult.getRecordMetadata().topic());
                    }
                });
    }
}
