package PatronAdapter;

public class ImpresoraAdapter implements Impresora {
    private ImpresoraAvanzada impresor;

    public ImpresoraAdapter() {
        impresor = new ImpresoraAvanzada();
    }

    @Override
    public void imprimir(String tipo_archivo, String nombre_archivo){
        if (tipo_archivo.equalsIgnoreCase("PDF")){
            impresor.imprmirPDF(tipo_archivo, nombre_archivo);
        }else if (tipo_archivo.equalsIgnoreCase("Texto plano")){
            impresor.imprmirTextoPlano(tipo_archivo, nombre_archivo);
        }else {
            throw new IllegalArgumentException("Error, tipo de archivo invalido");
        }
    }
}
