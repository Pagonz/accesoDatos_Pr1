/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pablo_jimenez_ad1_e1;

import java.io.Serializable;

/**
 *
 * @author Pablo
 */
public class Usuario implements Serializable{
    
    private String identificador;
    private String password;
    private String address;
    private int anio;

    public Usuario(String identificador, String password, String address, int anio) {
        this.identificador = identificador;
        this.password = password;
        this.address = address;
        this.anio = anio;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    @Override
    public String toString() {
        return "Usuario{" + "identificador=" + identificador + ", password=" + password + ", address=" + address + ", anio=" + anio + '}';
    }
    
    
    
    
    
    
    
}
