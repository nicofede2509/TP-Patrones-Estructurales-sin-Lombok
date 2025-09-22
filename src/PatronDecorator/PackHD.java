package PatronDecorator;

public class PackHD extends DecoSuscrip{
    public PackHD(Suscripcion suscripcion){
        super(suscripcion);
    }
    @Override
    public String descripcion(){
        return  suscripcion.descripcion() + " + pack HD";
    }
    @Override
    public int costo(){
        return suscripcion.costo() + 500;
    }

}
