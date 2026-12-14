package com.example.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;
    @Column(name = "descr")
    private String descr;

    private String img;

    @Column(name = "precio_unidad")
    private Long precioUnidad;

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;

    @Column(name = "pais_origen")
    private String paisOrigen;

    @Column(name = "id_cat")
    private Long idCat;

    @Column(name = "id_color")
    private Long idColor;

    public Producto() {}

    public Producto(Long id, String nombre, String descr, String img, Long precioUnidad,
                    LocalDate fechaCreacion, String paisOrigen, Long idCat, Long idColor) {
        this.id = id;
        this.nombre = nombre;
        this.descr = descr;
        this.img = img;
        this.precioUnidad = precioUnidad;
        this.fechaCreacion = fechaCreacion;
        this.paisOrigen = paisOrigen;
        this.idCat = idCat;
        this.idColor = idColor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescr() { return descr; }
    public void setDescr(String descr) { this.descr = descr; }

    public String getImg() { return img; }
    public void setImg(String img) { this.img = img; }

    public Long getPrecioUnidad() { return precioUnidad; }
    public void setPrecioUnidad(Long precioUnidad) { this.precioUnidad = precioUnidad; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getPaisOrigen() { return paisOrigen; }
    public void setPaisOrigen(String paisOrigen) { this.paisOrigen = paisOrigen; }

    public Long getIdCat() { return idCat; }
    public void setIdCat(Long idCat) { this.idCat = idCat; }

    public Long getIdColor() { return idColor; }
    public void setIdColor(Long idColor) { this.idColor = idColor; }
}