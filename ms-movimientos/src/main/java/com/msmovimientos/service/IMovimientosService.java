package com.msmovimientos.service;

import com.msmovimientos.entity.Movimientos;
import com.msmovimientos.request.MovimientosRequest;

import java.util.List;

public interface IMovimientosService {

    Movimientos guardaMovimiento(MovimientosRequest movimientoRequest);
    Movimientos actualizarMovimiento(MovimientosRequest movimientoRequest);
    Movimientos buscarMovimiento(int idMovimiento);
    String eliminarMovimiento(int idMovimiento);
    List listarMovimientos();

}
