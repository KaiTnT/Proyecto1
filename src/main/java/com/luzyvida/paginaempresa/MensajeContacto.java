package com.luzyvida.paginaempresa;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public class MensajeContacto {

    @NotBlank(message = "El nombre es obligatorio")
    String nombre;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no es válido")
    String correo;

    @NotBlank(message = "El mensaje no puede estar vacío")
    String mensaje;


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}