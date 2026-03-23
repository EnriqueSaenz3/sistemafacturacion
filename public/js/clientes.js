function guardarCliente() {

    let id = $("#clienteId").val();

    let data = {
        nombre: $("#nombre").val(),
        telefono: $("#telefono").val(),
        email: $("#email").val(),
        direccion: $("#direccion").val()
    };

    let url = "/Clientes/guardar";

    if (id) {
        url = "/Clientes/actualizar";
        data.id = id;
    }

    $.post(url, data, function () {

        limpiarFormulario();
        cerrarModal();
        cargarClientes();

    });

}


function editarCliente(id) {

    $.get("/Clientes/obtener", {id: id}, function (cliente) {

        $("#clienteId").val(cliente.id);
        $("#nombre").val(cliente.nombre);
        $("#telefono").val(cliente.telefono);
        $("#email").val(cliente.email);
        $("#direccion").val(cliente.direccion);

        abrirModal();

    });

}


function eliminarCliente(id) {

    if (!confirm("¿Eliminar cliente?")) return;

    $.post("/Clientes/eliminar", {id: id}, function () {
        cargarClientes();
    });

}


function cargarClientes() {

    $("#tablaClientes").load("/Clientes/lista #tablaClientes > *");

}


function limpiarFormulario() {

    $("#clienteId").val('');
    $("#nombre").val('');
    $("#telefono").val('');
    $("#email").val('');
    $("#direccion").val('');

}


function abrirModal() {
    let modal = new bootstrap.Modal(document.getElementById('modalCliente'));
    modal.show();
}

function cerrarModal() {
    let modal = bootstrap.Modal.getInstance(document.getElementById('modalCliente'));
    modal.hide();
}