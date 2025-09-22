package PatronProxy;

public class Usuario {
    private String nombre;
    private boolean permiso;

    public Usuario(String nombre, boolean permiso){
        this.nombre = nombre;
        this.permiso = permiso;
    }

    public boolean tienePermiso(){
        return permiso;
    }

    public String getNombre(){
        return nombre;
    }
}
