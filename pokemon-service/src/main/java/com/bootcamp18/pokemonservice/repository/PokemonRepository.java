package com.bootcamp18.pokemonservice.repository;

import com.bootcamp18.pokemonservice.entity.PokemonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PokemonRepository extends JpaRepository<PokemonEntity, String> {
    @Query(value = """
            SELECT jsonb_extract_path_text(raw_data, 'images', :imageSize)
            FROM mst_pokemon  WHERE id = :id
    """,
            nativeQuery = true)
    Optional<String> findImageUrlByIdAndSize(@Param("id") String id, @Param("imageSize") String imageSize);

    List<PokemonEntity> findByIdIn(List<String> ids);

    List<PokemonEntity> findByIdInAndRarity(List<String> ids, String rarity);
}
