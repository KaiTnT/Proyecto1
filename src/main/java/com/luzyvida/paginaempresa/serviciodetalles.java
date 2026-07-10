package com.luzyvida.paginaempresa;

public class serviciodetalles {
    String nombre;
    String descripcion;
    String icono;
    String imagen;

    public serviciodetalles(String nombre, String descripcion, String icono, String imagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.icono = icono;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getIcono() {
        return icono;
    }

    public String getImagen() {
        return imagen;
    }
}