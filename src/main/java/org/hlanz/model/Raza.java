package org.hlanz.model;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa una Raza de la Tierra Media
 */
@Entity
@Table(name = "raza")
public class Raza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "habilidad_especial", length = 100)
    private String habilidadEspecial;

    @Column(name = "reino_origen", length = 100)
    private String reinoOrigen;

    @Column(name = "esperanza_vida")
    private Integer esperanzaVida;

    // Relación uno a muchos con Personaje
    @OneToMany(mappedBy = "raza", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Personaje> personajes = new ArrayList<>();

    // Constructores
    public Raza() {
    }

    public Raza(String nombre, String habilidadEspecial, String reinoOrigen, Integer esperanzaVida) {
        this.nombre = nombre;
        this.habilidadEspecial = habilidadEspecial;
        this.reinoOrigen = reinoOrigen;
        this.esperanzaVida = esperanzaVida;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getHabilidadEspecial() {
        return habilidadEspecial;
    }

    public void setHabilidadEspecial(String habilidadEspecial) {
        this.habilidadEspecial = habilidadEspecial;
    }

    public String getReinoOrigen() {
        return reinoOrigen;
    }

    public void setReinoOrigen(String reinoOrigen) {
        this.reinoOrigen = reinoOrigen;
    }

    public Integer getEsperanzaVida() {
        return esperanzaVida;
    }

    public void setEsperanzaVida(Integer esperanzaVida) {
        this.esperanzaVida = esperanzaVida;
    }

    public List<Personaje> getPersonajes() {
        return personajes;
    }

    public void setPersonajes(List<Personaje> personajes) {
        this.personajes = personajes;
    }

    // Método auxiliar para añadir personaje
    public void addPersonaje(Personaje personaje) {
        personajes.add(personaje);
        personaje.setRaza(this);
    }

    @Override
    public String toString() {
        return "Raza{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", habilidadEspecial='" + habilidadEspecial + '\'' +
                ", reinoOrigen='" + reinoOrigen + '\'' +
                ", esperanzaVida=" + esperanzaVida +
                '}';
    }
}
