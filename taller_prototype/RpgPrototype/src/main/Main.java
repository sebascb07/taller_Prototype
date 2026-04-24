package main;

import model.*;
import registry.PrototypeRegistry;

public class Main {
    public static void main(String[] args) {

        PrototypeRegistry registry = new PrototypeRegistry();

       
        registry.registrarPrototipo("guerrero", new Guerrero());
        registry.registrarPrototipo("mago", new Mago());
        registry.registrarPrototipo("arquero", new Arquero());

       
        Guerrero g1 = (Guerrero) registry.obtenerPrototipo("guerrero").clone();
        g1.setNombre("Thor");
        g1.setNivel(5);

        Mago m1 = (Mago) registry.obtenerPrototipo("mago").clone();
        m1.setNombre("Merlin");
        m1.setNivel(10);

        Arquero a1 = (Arquero) registry.obtenerPrototipo("arquero").clone();
        a1.setNombre("Legolas");
        a1.setNivel(7);

       
        g1.mostrarInfo();
        m1.mostrarInfo();
        a1.mostrarInfo();
    }
}