/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.interfaces;

/**
 *
 * @author nidia
 */
public class TarjetaCredito implements PagoConDescuento {
    
    private String numeroTarjeta;

    public TarjetaCredito(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public void procesarPago(double monto) {
        System.out.println("Pagando " + monto + " con Tarjeta de Crédito: " + numeroTarjeta);
    }

    @Override
    public double aplicarDescuento(double monto) {
        double descuento = monto * 0.1; // 10% descuento
        System.out.println("Descuento aplicado: " + descuento);
        return monto - descuento;
    }
}

    

