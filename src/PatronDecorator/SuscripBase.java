package PatronDecorator;

public class SuscripBase implements Suscripcion{

    @Override
    public String descripcion() {
        return "Suscripción base";
    }

    @Override
    public int costo() {
        return 1000;
    }
}
