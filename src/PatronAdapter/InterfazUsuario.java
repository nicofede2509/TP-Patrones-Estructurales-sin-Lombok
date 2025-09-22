package PatronAdapter;

public class InterfazUsuario implements Impresora{
    private ImpresoraAdapter adaptador;
    @Override
    public void imprimir(String tipo_archivo, String nombre_archivo){
        /*switch (tipo_archivo){
            case "PDF":
                System.out.println("Imprimiendo archivo " + nombre_archivo + " en formato " + tipo_archivo);
                break;
            case "Texto plano":
                adaptador = new ImpresoraAdapter();
                adaptador.Imprimir(tipo_archivo, nombre_archivo);
                break;
        }*/
        if (tipo_archivo.equalsIgnoreCase("PDF")){
            System.out.println("Imprimiendo archivo '" + nombre_archivo + "' en formato " + tipo_archivo);
        }else {
            adaptador = new ImpresoraAdapter();
            adaptador.imprimir(tipo_archivo, nombre_archivo);
        }
    }
}
