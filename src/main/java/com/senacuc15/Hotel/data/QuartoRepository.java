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
public interface QuartoRepository extends JpaRepository<QuartoEntity, Integer> {

    @Query("""
        SELECT q FROM QuartoEntity q
        WHERE q.capacidade_adultos >= :adultos
          AND q.capacidade_criancas >= :criancas
          AND q.valor_diaria <= :valorMaximo
          AND q.id NOT IN (
              SELECT r.quarto.id FROM ReservaEntity r
              WHERE :dataCheckin < r.data_prev_checkout AND :dataCheckout > r.data_checkin
          )
    """)
    public List<QuartoEntity> buscarQuartosDisponiveis(
            @Param("adultos") int adultos,
            @Param("criancas") int criancas,
            @Param("valorMaximo") float valorMaximo,
            @Param("dataCheckin") LocalDate dataCheckin,
            @Param("dataCheckout") LocalDate dataCheckout
    );
}
