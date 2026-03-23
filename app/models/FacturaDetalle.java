package models;

import play.db.jpa.Model;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;

@Entity
public class FacturaDetalle extends Model {

    @ManyToOne
    public Factura factura;

    @ManyToOne
    public Producto producto;

    public Integer cantidad;

    public Double precio;

    public Double subtotal;

}