package PatronDecorator;

public abstract class DecoSuscrip implements Suscripcion{
    protected Suscripcion suscripcion;

    public DecoSuscrip(Suscripcion suscripcion) {
        this.suscripcion = suscripcion;
    }
    @Override
    public String descripcion(){
        return suscripcion.descripcion();
    }
    @Override
    public int costo(){
        return suscripcion.costo();
    }
}
