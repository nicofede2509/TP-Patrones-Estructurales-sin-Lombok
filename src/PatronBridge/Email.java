package PatronBridge;

public class Email implements MedioNotif{

    @Override
    public String enviarNotif() {
        return "e-mail";
    }
}
