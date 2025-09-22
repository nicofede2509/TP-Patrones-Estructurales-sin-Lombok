package PatronFlyweight;

import java.util.*;

public class FabricaDeArboles {
    private Map<String, Arbol> arboles = new HashMap<>();
    private List<String> posiciones = new ArrayList<>();//Maneja un arreglo de posiciones para evitar dibujar dos árboles en la misma posición.

    public Arbol obtenerArbol(String tipoArbol){
        Arbol arbol = arboles.get(tipoArbol);
        if(arbol == null){
            arbol = new ArbolConcreto(tipoArbol);
            arboles.put(tipoArbol, arbol);
        }
        return arbol;
    }
    public boolean agregarPosicionUnica(int x, int y){
        String pos = x + "," + y;
        if (posiciones.contains(pos)) {
            return false; // Si la posición ya existe, no se agrega
        }
        posiciones.add(pos);
        return true; // Posición agregada exitosamente
    }
}
