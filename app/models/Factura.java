package models;

import play.db.jpa.Model;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;

import java.util.Date;

@Entity
public class Factura extends Model {

    @ManyToOne
    public Cliente cliente;

    public Date fecha;

    public Double total;

}