package PatronProxy;

public class ArchivoProxy implements Archivo{
    private String nombre;
    private Usuario usuario;
    private ArchivoReal archivoReal;

    public ArchivoProxy(ArchivoReal archivoReal, Usuario usuario){
        this.archivoReal = archivoReal;
        this.usuario = usuario;
    }

    @Override
    public void mostrar() throws IllegalAccessException {
        if (usuario.tienePermiso()){
            if (archivoReal == null){
                archivoReal = new ArchivoReal(nombre);
            }
            archivoReal.mostrar();
        }else{
            System.out.println("Acceso denegado para el usuario: "+usuario.getNombre());
            throw new IllegalAccessException("El usuario " + usuario.getNombre() + " no posee permisos suficientes.");
        }
    }
}
