/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senacuc15.Hotel.data;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author aulas
 */
@Repository
public interface ReservaRepository extends JpaRepository<ReservaEntity, Integer> {

    List<ReservaEntity> findByHospedeId(Integer hospedeId);

    @Query("""
        SELECT r FROM ReservaEntity r
        WHERE r.quarto.id = :quartoId
        AND r.data_checkout IS NULL
        AND :checkin < r.data_prev_checkout
        AND :checkout > r.data_checkin
    """)
    List<ReservaEntity> findReservasConflitantes(
            @Param("quartoId") Integer quartoId,
            @Param("checkin") LocalDate checkin,
            @Param("checkout") LocalDate checkout
    );
}
