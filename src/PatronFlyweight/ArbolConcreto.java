package PatronFlyweight;

public class ArbolConcreto implements Arbol{
    private final String tipoArbol; //Estado extrínseco.

    public ArbolConcreto(String tipoArbol) {
        this.tipoArbol = tipoArbol;
        System.out.println("Creando árbol de tipo " + tipoArbol);
    }


    @Override
    public void dibuijar(int x, int y) {
        System.out.println("Dibujando árbol de tipo " + tipoArbol + " en posición (" + x + ", " + y + ")");
    }
}
