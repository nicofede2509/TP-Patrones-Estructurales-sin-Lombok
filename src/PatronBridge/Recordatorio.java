package PatronBridge;

public class Recordatorio extends TipoNotif{
    public Recordatorio(MedioNotif medio) {
        super(medio);
    }

    @Override
    public void notificar() {
        System.out.println("Enviando recordatorio mediante " + medio.enviarNotif() + ".");
    }

}
