package controllers;

import play.mvc.Controller;
import models.Cliente;

import java.util.List;

public class Clientes extends Controller {

    public static void lista() {
        List<Cliente> clientes = Cliente.findAll();
        render(clientes);
    }

    public static void guardar(String nombre, String telefono, String email, String direccion) {

        Cliente cliente = new Cliente();
        cliente.nombre = nombre;
        cliente.telefono = telefono;
        cliente.email = email;
        cliente.direccion = direccion;

        cliente.save();

        renderText("OK");
    }

    public static void obtener(Long id) {
    Cliente cliente = Cliente.findById(id);
    renderJSON(cliente);
}

public static void actualizar(Long id, String nombre, String telefono, String email, String direccion) {

    Cliente cliente = Cliente.findById(id);

    cliente.nombre = nombre;
    cliente.telefono = telefono;
    cliente.email = email;
    cliente.direccion = direccion;

    cliente.save();

    renderText("OK");
}

public static void eliminar(Long id) {
    Cliente cliente = Cliente.findById(id);
    cliente.delete();

    renderText("OK");
}

}