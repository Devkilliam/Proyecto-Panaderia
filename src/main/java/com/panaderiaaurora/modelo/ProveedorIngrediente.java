package com.panaderiaaurora.modelo;

import java.math.BigDecimal;

public class ProveedorIngrediente {

    private Long idProveedor;
    private Long idIngrediente;
    private BigDecimal costoReferencial;

    public ProveedorIngrediente() {
    }

    public Long getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Long idProveedor) {
        this.idProveedor = idProveedor;
    }

    public Long getIdIngrediente() {
        return idIngrediente;
    }

    public void setIdIngrediente(Long idIngrediente) {
        this.idIngrediente = idIngrediente;
    }

    public BigDecimal getCostoReferencial() {
        return costoReferencial;
    }

    public void setCostoReferencial(BigDecimal costoReferencial) {
        this.costoReferencial = costoReferencial;
    }
}