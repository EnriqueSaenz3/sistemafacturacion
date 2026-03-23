package models;

import play.db.jpa.Model;
import javax.persistence.Entity;

@Entity
public class Producto extends Model {

    public String nombre;

    public String descripcion;

    public Double precio;

    public Producto() {
    }

    public Producto(String nombre, String descripcion, Double precio){
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }

}