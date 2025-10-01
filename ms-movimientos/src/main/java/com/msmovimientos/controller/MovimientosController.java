package com.msmovimientos.controller;

import com.msmovimientos.entity.Movimientos;
import com.msmovimientos.logic.MovimientosLogic;
import com.msmovimientos.request.MovimientosRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movimientos")
public class MovimientosController {

    @Autowired
    MovimientosLogic movimientosLogic;

    @GetMapping
    public ResponseEntity<List<Movimientos>> listarMovimientos() {
        List<Movimientos> listaMovimientos = new ArrayList<>();
        listaMovimientos = movimientosLogic.listarMovimientos();
        return new ResponseEntity<List<Movimientos>>(listaMovimientos,  HttpStatusCode.valueOf(200));
    }

    @PostMapping
    public ResponseEntity<Movimientos> guardarMovimientos(@Valid @RequestBody MovimientosRequest movimientosRequest) {
        Movimientos movimiento = movimientosLogic.guardaMovimiento(movimientosRequest);
        return new ResponseEntity<Movimientos>(movimiento,  HttpStatusCode.valueOf(200));
    }

    @PutMapping
    public ResponseEntity<Movimientos> actualizarMovimientos(@RequestBody MovimientosRequest movimientosRequest) {
        Movimientos movimiento = movimientosLogic.actualizarMovimiento(movimientosRequest);
        return new ResponseEntity<Movimientos>(movimiento,  HttpStatusCode.valueOf(200));
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<Movimientos> buscarMovimientosPorId(@PathVariable int id) {
        Movimientos movimiento =movimientosLogic.buscarMovimiento(id);
        return new ResponseEntity<Movimientos>(movimiento,  HttpStatusCode.valueOf(200));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminarMovimiento(@PathVariable int id) {
        String mensaje = movimientosLogic.eliminarMovimiento(id);
        return new ResponseEntity<String>(mensaje,  HttpStatusCode.valueOf(200));
    }

}
