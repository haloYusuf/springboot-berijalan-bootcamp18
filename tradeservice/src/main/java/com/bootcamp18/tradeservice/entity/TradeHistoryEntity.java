package com.bootcamp18.tradeservice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "trn_trade_history")
@Data
public class TradeHistoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // FK ke mst_users.id
    @Column(name = "requester_id", nullable = false)
    private Long requesterId;

    // FK ke mst_users.id
    @Column(name = "receiver_id", nullable = false)
    private Long receiverId;

    // FK ke mst_pokemon.id
    @Column(name = "requester_pokemon_id", nullable = false)
    private String requesterPokemonId;

    // FK ke mst_pokemon.id
    @Column(name = "receiver_pokemon_id", nullable = false)
    private String receiverPokemonId;

    // Status transaksi dengan nilai default "Completed" di level Java
    @Column(name = "status", nullable = false)
    private String status = "Completed";

    // Waktu transaksi otomatis terisi waktu sekarang saat data dimasukkan (PostgreSQL)
    @Column(
            name = "traded_at",
            nullable = false,
            updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT NOW()"
    )
    private LocalDateTime tradedAt;
}
