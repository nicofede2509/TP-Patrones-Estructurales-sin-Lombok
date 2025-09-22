package PatronBridge;
public abstract class TipoNotif {
    protected MedioNotif medio;

    public TipoNotif(MedioNotif medio) {
        this.medio = medio;
    }
    public abstract void notificar();
}
