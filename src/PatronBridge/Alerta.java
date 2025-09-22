package PatronBridge;

public class Alerta extends TipoNotif{

    public Alerta(MedioNotif medio) {
        super(medio);
    }

    @Override
    public void notificar() {
        System.out.println("Enviando alerta mediante " + medio.enviarNotif() + ".");
    }
}
