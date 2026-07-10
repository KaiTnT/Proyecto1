package com.luzyvida.paginaempresa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ElementCollection;
import java.util.List;

@Entity
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String nombre;
    int anioFundacion;
    boolean estaActiva;
    String direccion;

    @ElementCollection
    List<String> servicios;

    String telefono;
    String correo;

    public Empresa() {
    }

    public Empresa(String nombre, int anioFundacion, boolean estaActiva, String direccion, List<String> servicios, String telefono, String correo) {
        this.nombre = nombre;
        this.anioFundacion = anioFundacion;
        this.estaActiva = estaActiva;
        this.direccion = direccion;
        this.servicios = servicios;
        this.telefono = telefono;
        this.correo = correo;
    }

    public void mostrarInfo() {
        System.out.println("Empresa: " + nombre);
        System.out.println("Fundada en: " + anioFundacion);
        if (estaActiva) {
            System.out.println("Estado: Activa");
        } else {
            System.out.println("Estado: Inactiva");
        }
        System.out.println("Dirección: " + direccion);
        System.out.println("Servicios:");
        for (String servicio : servicios) {
            System.out.println("- " + servicio);
        }
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getAnioFundacion() {
        return anioFundacion;
    }

    public boolean isEstaActiva() {
        return estaActiva;
    }

    public String getDireccion() {
        return direccion;
    }

    public List<String> getServicios() {
        return servicios;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }
}