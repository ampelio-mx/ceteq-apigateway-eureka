package com.msmovimientos.logic;

import com.msmovimientos.entity.Movimientos;
import com.msmovimientos.repository.IMovimientosRepository;
import com.msmovimientos.request.MovimientosRequest;
import com.msmovimientos.service.IMovimientosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovimientosLogic implements IMovimientosService {

    @Autowired
    IMovimientosRepository movimientosRepository;

    @Override
    public Movimientos guardaMovimiento(MovimientosRequest movimientoRequest) {
       Movimientos movimiento = new Movimientos();
       movimiento.setCuentaId(movimientoRequest.getCuentaId());
       movimiento.setFecha(movimientoRequest.getFecha());
       movimiento.setTipoOperacion(movimientoRequest.getTipoOperacion());
       movimiento.setMonto(movimientoRequest.getMonto());
       movimientosRepository.save(movimiento);
       return movimiento;
    }

    @Override
    public Movimientos actualizarMovimiento(MovimientosRequest movimientoRequest) {
        Movimientos movimiento = movimientosRepository.findById(movimientoRequest.getMovId()).get();
        System.out.println("id recibido: " + movimientoRequest.getCuentaId());
        movimiento.setCuentaId(movimientoRequest.getCuentaId());
        movimiento.setFecha(movimientoRequest.getFecha());
        movimiento.setTipoOperacion(movimientoRequest.getTipoOperacion());
        movimiento.setMonto(movimientoRequest.getMonto());
        movimientosRepository.save(movimiento);
        return movimiento;

    }

    @Override
    public Movimientos buscarMovimiento(int idMovimiento) {
        return movimientosRepository.findById(idMovimiento).get();
    }

    @Override
    public String eliminarMovimiento(int idMovimiento) {
        movimientosRepository.deleteById(idMovimiento);
        return "Movimiento eliminado";
    }

    @Override
    public List listarMovimientos() {
        return movimientosRepository.findAll();
    }
}
