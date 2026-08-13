package com.bootcamp18.training.repository;

import com.bootcamp18.training.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> /* entitinya dan tipe data id entitinya */ {
    Optional<UserEntity> findByEmail(String email); //Optional = bisa ada / engga, maks 1 data

//    @Query("Select u FROM UserEntitiy Where u.email = :email")
//    Optional<UserEntity> findUserByEmailJPQL(@Param("email") String email);

    boolean existsByEmail(String email);
}
