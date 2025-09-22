package PatronProxy;

public class ArchivoReal implements Archivo{
    private String nombre;

    public ArchivoReal(String nombre){
        this.nombre = nombre;
        cargarDesdeDisco();
    }

    private void cargarDesdeDisco(){
        System.out.println("Cargando archivo: "+ nombre);
    }

    @Override
    public void mostrar(){
        System.out.println("Abriendo archivo: "+ nombre);
    }
}
