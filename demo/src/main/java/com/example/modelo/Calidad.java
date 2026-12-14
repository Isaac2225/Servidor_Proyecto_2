package com.example.modelo;

public class Calidad {
    private Long id;
    private char tipo;

    public Calidad () {}

    public Calidad(Long id, char tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public char getTipo() {
        return tipo;
    }

    public void setTipo(char tipo) {
        this.tipo = tipo;
    }
}
