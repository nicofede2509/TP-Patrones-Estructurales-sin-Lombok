package PatronBridge;

public class Promocion extends TipoNotif{

    public Promocion(MedioNotif medio) {
        super(medio);
    }

    @Override
    public void notificar() {
        System.out.println("Enviando promoción mediante " + medio.enviarNotif() + ".");
    }
}
