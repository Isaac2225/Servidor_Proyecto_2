package com.example.modelo;

public class Material {
    private Long id;
    private Long precioMaterial;
    private Long idProveedor;
    private Long idCat;
    private Long idCalidad;

    public Material () {}

    public Material(Long id, Long precioMaterial, Long idProveedor, Long idCat, Long idCalidad) {
        this.id = id;
        this.precioMaterial = precioMaterial;
        this.idProveedor = idProveedor;
        this.idCat = idCat;
        this.idCalidad = idCalidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPrecioMaterial() {
        return precioMaterial;
    }

    public void setPrecioMaterial(Long precioMaterial) {
        this.precioMaterial = precioMaterial;
    }

    public Long getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Long idProveedor) {
        this.idProveedor = idProveedor;
    }

    public Long getIdCat() {
        return idCat;
    }

    public void setIdCat(Long idCat) {
        this.idCat = idCat;
    }

    public Long getIdCalidad() {
        return idCalidad;
    }

    public void setIdCalidad(Long idCalidad) {
        this.idCalidad = idCalidad;
    }
}
