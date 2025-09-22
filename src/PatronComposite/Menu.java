package PatronComposite;

import PatronComposite.ElementoMenu;

import java.util.ArrayList;
import java.util.List;

public class Menu implements ElementoMenu {
    private String nombre;
    private List<ElementoMenu> elementos = new ArrayList<>();

    public Menu(String nombre) {
        this.nombre = nombre;
    }

    public void agregarElemento(ElementoMenu elemento) {
        elementos.add(elemento);
    }

    @Override
    public void mostrar() {
        System.out.println(nombre);
        int i = 1;
        for (ElementoMenu elemento : elementos) {
            if (elemento instanceof Menu) {
                System.out.println("Menú con menú interno");
            }
            elemento.mostrar();
            i++;
        }
    }
}
