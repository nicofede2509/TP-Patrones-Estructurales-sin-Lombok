package PatronDecorator;

public class PackDescargasOffline extends DecoSuscrip{

    public PackDescargasOffline(Suscripcion suscripcion) {
        super(suscripcion);
    }
    @Override
    public String descripcion(){
        return suscripcion.descripcion() + " + pack de Descargas Offline";
    }

    @Override
    public int costo() {
        return suscripcion.costo() + 700;
    }
}
