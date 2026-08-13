package com.bootcamp18.pokemonservice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "mst_user_pokemon")
@Data
public class UserPokemonEntity {
    @Id // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto Increment
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "pokemon_id", nullable = false)
    private String pokemonId;

    @Column(
            name = "acquired_at",
            nullable = false,
            updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT NOW()"
    )
    private LocalDateTime acquiredAt;
}
