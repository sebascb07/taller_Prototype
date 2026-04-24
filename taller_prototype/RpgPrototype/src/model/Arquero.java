package model;
 

import prototype.Prototype;

public class Arquero extends Personaje implements Prototype<Arquero> {

    public Arquero() {
        this.clase = "Arquero";
        this.nivel = 1;
        this.puntosVida = 100;
        this.puntosEnergia = 120;
    }

    public Arquero(Arquero a) {
        super(a);
    }

    @Override
    public Arquero clone() {
        return new Arquero(this);
    }
}
