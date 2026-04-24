package registry;

import java.util.HashMap;
import java.util.Map;
import prototype.Prototype;

public class PrototypeRegistry {

    private Map<String, Prototype<?>> prototipos = new HashMap<>();

    public void registrarPrototipo(String nombre, Prototype<?> prototipo) {
        prototipos.put(nombre, prototipo);
    }

    public Prototype<?> obtenerPrototipo(String nombre) {
        return prototipos.get(nombre);
    }
}