package com.bootcamp18.pokemonservice.config;

import com.bootcamp18.pokemonservice.dto.response.ResPokemonDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.cache.autoconfigure.RedisCacheManagerBuilderCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.jedis.JedisClientConfiguration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import redis.clients.jedis.JedisPoolConfig;

import java.time.Duration;

@Slf4j
@Configuration
@EnableCaching
public class RedisConfig {
    @Value("${spring.cache.host}")
    private String redisHost;

    @Value("${spring.cache.port}")
    private int redisPort;

    @Bean
    public JedisConnectionFactory connectionFactory(){
        RedisStandaloneConfiguration conf = new RedisStandaloneConfiguration(
                redisHost, redisPort
        );

        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setMaxTotal(100); //Jumlah max koneksi yang dibuat redis
        poolConfig.setMaxIdle(80); //Jumlah max yang dibiarkan idle
        poolConfig.setMinIdle(20); //Jumlah min yang standby
        poolConfig.setTestOnBorrow(true); //Memastikan koneksi ditest saat diambil dari pool
        poolConfig.setTestWhileIdle(false); //Memastikan test koneksi saat koneksi sedang idle dalam pool

        JedisClientConfiguration jedisClientConfig = JedisClientConfiguration.builder()
                .connectTimeout(Duration.ofMillis(150000)) // Batas Waktu untuk buat koneksi baru
                .readTimeout(Duration.ofMillis(150000)) // Batas Watu read
                .usePooling()
                .poolConfig(poolConfig)
                .build();

        return new JedisConnectionFactory(conf, jedisClientConfig);
    }

    @Bean
    public RedisCacheManagerBuilderCustomizer redisCacheManagerBuilderCustomizer(
            ObjectMapper objectMapper //Mengubah object java ke json dan sebaliknya
    ) {
        return builder -> {
            builder.cacheDefaults(
                    RedisCacheConfiguration.defaultCacheConfig()
                            .entryTtl(Duration.ofMinutes(2))
                            .computePrefixWith(
                                    cacheName -> "batch18:" + cacheName + ":"
                            )
                            .disableCachingNullValues()
            );

            builder.withCacheConfiguration("pokemon",
                    RedisCacheConfiguration.defaultCacheConfig()
                            .entryTtl(Duration.ofMinutes(2))
                            .computePrefixWith(
                                    cacheName ->
                                            "batch18-khusus:" + cacheName + ":"
                            )
                            .serializeValuesWith(
                                    RedisSerializationContext.SerializationPair
                                            .fromSerializer(
                                                    new Jackson2JsonRedisSerializer<>(
                                                            objectMapper,
                                                            ResPokemonDto.class
                                                    )
                                            )
                            )
            );
        };
    }

    @Bean
    public RedisTemplate<String, Object> redisTemplate(JedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        template.setKeySerializer(new PrefixStringRedisSerializer("batch18:"));
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer()); // Value jadi JSON
        return template;
    }

    @Bean
    public RedisTemplate<String, String> redisStringTemplate(JedisConnectionFactory connectionFactory) {
        RedisTemplate<String, String> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        template.setKeySerializer(new PrefixStringRedisSerializer("batch18:"));
        template.setValueSerializer(new StringRedisSerializer()); // Value jadi String
        return template;
    }
}
