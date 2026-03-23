package models;

import play.db.jpa.Model;
import javax.persistence.Entity;

@Entity
public class Cliente extends Model {

    public String nombre;

    public String telefono;

    public String email;

    public String direccion;

}