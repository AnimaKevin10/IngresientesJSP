package org.example.model;

import javax.persistence.*;

/**
 *
 * @author AnimaKevin
 */

@Entity
@Table(name = "ingrediente")
public class Ingrediente {

    @Id
    @Column(name = "id_ingrediente")
    private int id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "costo_unitario")
    private double costo;

    @Column(name = "unidad_medida")
    private String unidadMedida;

    @Column(name = "stock_actual")
    private int stockActual;

    @Column(name = "nivel_minimo")
    private int nivelMinimo;

    public Ingrediente() {
    }

    // GETTERS Y SETTERS

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }

    public int getNivelMinimo() {
        return nivelMinimo;
    }

    public void setNivelMinimo(int nivelMinimo) {
        this.nivelMinimo = nivelMinimo;
    }
}
