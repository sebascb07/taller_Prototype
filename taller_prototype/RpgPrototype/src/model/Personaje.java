package model;

public abstract class Personaje {
    protected String nombre;
    protected String clase;
    protected int nivel;
    protected int puntosVida;
    protected int puntosEnergia;

    public Personaje() {}

    
    public Personaje(Personaje p) {
        this.nombre = p.nombre;
        this.clase = p.clase;
        this.nivel = p.nivel;
        this.puntosVida = p.puntosVida;
        this.puntosEnergia = p.puntosEnergia;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Clase: " + clase);
        System.out.println("Nivel: " + nivel);
        System.out.println("Vida: " + puntosVida);
        System.out.println("Energía: " + puntosEnergia);
        System.out.println("----------------------");
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNivel(int nivel) { this.nivel = nivel; }
}
