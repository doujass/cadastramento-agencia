package com.agencias.model;

import jakarta.persistence.*;

@Entity
@Table(name = "agencias")
public class Agencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double posX;
    private double posY;

    public Agencia() {}

    public Agencia(double posX, double posY) {
        this.posX = posX;
        this.posY = posY;
    }

    public Long getId() { return id; }
    public double getPosX() { return posX; }
    public void setPosX(double posX) { this.posX = posX; }
    public double getPosY() { return posY; }
    public void setPosY(double posY) { this.posY = posY; }

    @Override
    public String toString() {
        return "Agencia{id=" + id + ", posX=" + posX + ", posY=" + posY + '}';
    }
}
