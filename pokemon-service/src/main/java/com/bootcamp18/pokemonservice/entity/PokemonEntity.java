package com.bootcamp18.pokemonservice.entity;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "mst_pokemon")
@Data
public class PokemonEntity {
    @Id
    private String id;

    @Column(name = "name")
    private String name;

    @Column(name = "rarity")
    private String rarity;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private JsonNode rawData;
}
