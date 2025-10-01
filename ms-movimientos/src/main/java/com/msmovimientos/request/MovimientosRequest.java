package com.msmovimientos.request;

import jakarta.persistence.Column;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

public class MovimientosRequest {

    private int movId;
    private int cuentaId; //validación personalizada
    private LocalDate fecha;
    @NotNull(message = "Debe llenar este campo")
    private String tipoOperacion; //validación personalizada
    @Min(value=200, message = "El importe mínimo es de 200")
    private int monto;

    public MovimientosRequest() {
    }

    public MovimientosRequest(int movId, int cuentaId, LocalDate fecha, String tipoOperacion, int monto) {
        this.movId = movId;
        this.cuentaId = cuentaId;
        this.fecha = fecha;
        this.tipoOperacion = tipoOperacion;
        this.monto = monto;
    }

    public int getMovId() {
        return movId;
    }

    public void setMovId(int movId) {
        this.movId = movId;
    }

    public int getCuentaId() {
        return cuentaId;
    }

    public void setCuentaId(int cuentaId) {
        this.cuentaId = cuentaId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getTipoOperacion() {
        return tipoOperacion;
    }

    public void setTipoOperacion(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }

    public int getMonto() {
        return monto;
    }

    public void setMonto(int monto) {
        this.monto = monto;
    }

    @Override
    public String toString() {
        return "MovimientosRequest{" +
                "movId=" + movId +
                ", cuentaId=" + cuentaId +
                ", fecha=" + fecha +
                ", tipoOperacion='" + tipoOperacion + '\'' +
                ", monto=" + monto +
                '}';
    }
}
