package com.bootcamp18.pokemonservice.repository;

import com.bootcamp18.pokemonservice.entity.UserPokemonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserPokemonRepository extends JpaRepository<UserPokemonEntity, Long> {
    boolean existsByUserId(Long userId);

    @Query("SELECT u.pokemonId FROM UserPokemonEntity u WHERE u.userId = :userId")
    List<String> findPokemonIdsByUserId(@Param("userId") Long userId);

    boolean existsByUserIdAndPokemonId(Long userId, String pokemonId);

    void deleteByUserIdAndPokemonId(Long userId, String pokemonId);
}
