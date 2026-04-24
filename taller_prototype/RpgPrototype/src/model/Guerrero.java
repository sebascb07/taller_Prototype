package model;

import prototype.Prototype;

public class Guerrero extends Personaje implements Prototype<Guerrero> {

    public Guerrero() {
        this.clase = "Guerrero";
        this.nivel = 1;
        this.puntosVida = 150;
        this.puntosEnergia = 50;
    }

    public Guerrero(Guerrero g) {
        super(g);
    }

    @Override
    public Guerrero clone() {
        return new Guerrero(this);
    }
}