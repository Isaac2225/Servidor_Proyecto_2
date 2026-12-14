package com.example.modelo;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "pedidos")
public class Pedidos {

    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;
    @Column(name = "descripción")
    private String descr;
    @Column(name = "fecha_compra")
    private LocalDate fechaCompra;
    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;
    @Column(name = "número_artículo")
    private Long nArticulo;
    @Column(name = "precio_total")
    private Long precioTotal;
    @Column(name = "devolución")
    private Long devolucion;
    @Column(name = "id_cliente")
    private Long idCliente;

    public Pedidos () {}

    public Pedidos(Long id, String nombre, String descr, LocalDate fechaCompra, LocalDate fechaEntrega, Long nArticulo, Long precioTotal, Long devolucion, Long idCliente) {
        this.id = id;
        this.nombre = nombre;
        this.descr = descr;
        this.fechaCompra = fechaCompra;
        this.fechaEntrega = fechaEntrega;
        this.nArticulo = nArticulo;
        this.precioTotal = precioTotal;
        this.devolucion = devolucion;
        this.idCliente = idCliente;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public LocalDate getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDate fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public Long getnArticulo() {
        return nArticulo;
    }

    public void setnArticulo(Long nArticulo) {
        this.nArticulo = nArticulo;
    }

    public Long getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(Long precioTotal) {
        this.precioTotal = precioTotal;
    }

    public Long getDevolucion() {
        return devolucion;
    }

    public void setDevolucion(Long devolucion) {
        this.devolucion = devolucion;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }
}
