package PatronDecorator;

public class PackUltraHD extends DecoSuscrip{

    public PackUltraHD(Suscripcion suscripcion) {
        super(suscripcion);
    }
    @Override
    public String descripcion(){
        return suscripcion.descripcion() + " + pack UltraHD";
    }

    @Override
    public int costo() {
        return suscripcion.costo() + 1000;
    }
}
