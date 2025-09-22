package PatronComposite;

public class Plato implements ElementoMenu{
    private String nombre;

    public Plato(String nombre){
        this.nombre = nombre;
    }

    @Override
    public void mostrar() {
        System.out.println(nombre);
    }
}
