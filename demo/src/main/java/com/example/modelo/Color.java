package com.example.modelo;

public class Color {
    private Long id;
    private String hex;
    private String nombre;

    public Color () {}

    public Color(Long id, String hex, String nombre) {
        this.id = id;
        this.hex = hex;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHex() {
        return hex;
    }

    public void setHex(String hex) {
        this.hex = hex;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
