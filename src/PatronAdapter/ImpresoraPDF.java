package PatronAdapter;

public class ImpresoraPDF implements Impresora {
    @Override
    public void imprimir(String tipo_archivo, String nombre_archivo){
        System.out.println("Imprimiendo archivo '" + nombre_archivo + "' en formato " + tipo_archivo + ".");
    }
}
