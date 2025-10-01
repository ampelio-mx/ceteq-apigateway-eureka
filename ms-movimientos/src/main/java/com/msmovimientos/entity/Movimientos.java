package com.msmovimientos.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="MOVIMIENTOS")
public class Movimientos implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="MOV_ID", columnDefinition = "NUMBER")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int movId;
    @Column(name="CUENTA_ID", columnDefinition = "NUMBER")
    private int cuentaId;
    @Column(name="FECHA", columnDefinition = "DATE")
    private LocalDate fecha;
    @Column(name="TIPO_OPERACION", columnDefinition = "NVARCHAR2")
    private String tipoOperacion;
    @Column(name="MONTO", columnDefinition = "NUMBER")
    private int monto;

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
}
