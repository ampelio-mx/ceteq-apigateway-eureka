package com.msmovimientos.repository;

import com.msmovimientos.entity.Movimientos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMovimientosRepository extends JpaRepository<Movimientos, Integer> {
}
