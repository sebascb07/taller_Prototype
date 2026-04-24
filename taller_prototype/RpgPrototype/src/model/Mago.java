package model;

import prototype.Prototype;

public class Mago extends Personaje implements Prototype<Mago> {

    public Mago() {
        this.clase = "Mago";
        this.nivel = 1;
        this.puntosVida = 80;
        this.puntosEnergia = 200;
    }

    public Mago(Mago m) {
        super(m);
    }

    @Override
    public Mago clone() {
        return new Mago(this);
    }
}