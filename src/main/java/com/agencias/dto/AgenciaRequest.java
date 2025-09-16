package com.agencias.dto;

public class AgenciaRequest {
    private Double posX;
    private Double posY;

    public Double getPosX() { return posX; }
    public void setPosX(Double posX) { this.posX = posX; }
    public Double getPosY() { return posY; }
    public void setPosY(Double posY) { this.posY = posY; }

    @Override
    public String toString() {
        return "AgenciaRequest{posX=" + posX + ", posY=" + posY + '}';
    }
}
