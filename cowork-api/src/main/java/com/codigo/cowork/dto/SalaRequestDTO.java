package com.codigo.cowork.dto;

public class SalaRequestDTO {
    private String codigo;
    private String nombre;
    private Integer capacidad;
    private String ubicacion;
   // private boolean activa;
    /*crear 2 constructores vacio con parametros
     * y los get - set */

    public SalaRequestDTO() {
    }

    public SalaRequestDTO(String codigo, String nombre, Integer capacidad, String ubicacion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.ubicacion = ubicacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
}
